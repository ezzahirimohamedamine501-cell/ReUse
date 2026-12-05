/* 
* Projet       : ReUse 
* Fichier      : AddProductActivity.java 
* Description  : Formulaire de publication et modification d'une annonce 
* Responsable(s) : 
*   - EZZAHIRI Mohamed Amine 
*/

package com.example.reuse.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;

import com.example.reuse.R;
import com.example.reuse.data.DataStore;
import com.example.reuse.model.Product;
import com.example.reuse.util.Categories;
import com.example.reuse.util.Format;

import java.util.Calendar;

public class AddProductActivity extends BaseActivity {
    private EditText edtTitle;
    private EditText edtDescription;
    private EditText edtPrice;
    private Spinner spinCategory;
    private RadioGroup rgCondition;
    private CheckBox chkNegotiable;
    private Product editing;
    private String userName;

    /** Reçoit le prix suggéré renvoyé par PriceEstimatorActivity (setResult). */
    private final ActivityResultLauncher<Intent> estimatorLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    double suggested = result.getData().getDoubleExtra("suggestedPrice", -1);
                    if (suggested >= 0) {
                        edtPrice.setText(String.valueOf(Math.round(suggested)));
                        Toast.makeText(this, R.string.price_suggested_applied, Toast.LENGTH_SHORT).show();
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_product);
        enableUp();

        edtTitle = findViewById(R.id.edtTitle);
        edtDescription = findViewById(R.id.edtDescription);
        edtPrice = findViewById(R.id.edtPrice);
        spinCategory = findViewById(R.id.spinCategory);
        rgCondition = findViewById(R.id.rgCondition);
        chkNegotiable = findViewById(R.id.chkNegotiable);
        Button btnEstimate = findViewById(R.id.btnEstimate);
        Button btnPublish = findViewById(R.id.btnPublish);
        View boxPhoto = findViewById(R.id.boxPhoto);

        ArrayAdapter<CharSequence> catAdapter = ArrayAdapter.createFromResource(this,
                R.array.categories_form, android.R.layout.simple_spinner_item);
        catAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinCategory.setAdapter(catAdapter);

        userName = getIntent().getStringExtra("userName");
        if (userName == null && DataStore.get().currentUser != null) {
            userName = DataStore.get().currentUser.name;
        }

        // Mode édition : on reçoit l'identifiant de l'annonce à modifier
        int editId = getIntent().getIntExtra("productId", -1);
        if (editId != -1) {
            editing = DataStore.get().findById(editId);
        }
        if (editing != null) {
            setTitle(R.string.title_edit);
            edtTitle.setText(editing.title);
            edtDescription.setText(editing.description);
            edtPrice.setText(String.valueOf(Math.round(editing.price)));
            chkNegotiable.setChecked(editing.negotiable);
            Format.select(spinCategory, editing.category);
            selectCondition(editing.condition);
            btnPublish.setText(R.string.btn_save);
        }

        boxPhoto.setOnClickListener(v ->
                Toast.makeText(this, R.string.add_photo_toast, Toast.LENGTH_LONG).show());

        btnEstimate.setOnClickListener(v -> {
            Intent intent = new Intent(this, PriceEstimatorActivity.class);
            intent.putExtra("category", spinCategory.getSelectedItem().toString());
            intent.putExtra("condition", getSelectedCondition());
            estimatorLauncher.launch(intent);
        });

        btnPublish.setOnClickListener(v -> publish());
    }

    private String getSelectedCondition() {
        int checked = rgCondition.getCheckedRadioButtonId();
        if (checked == -1) return null;
        return ((RadioButton) findViewById(checked)).getText().toString();
    }

    private void selectCondition(String condition) {
        for (int i = 0; i < rgCondition.getChildCount(); i++) {
            RadioButton rb = (RadioButton) rgCondition.getChildAt(i);
            if (rb.getText().toString().equals(condition)) {
                rb.setChecked(true);
                return;
            }
        }
    }

    private void publish() {
        String title = edtTitle.getText().toString().trim();
        String description = edtDescription.getText().toString().trim();
        String condition = getSelectedCondition();
        String category = spinCategory.getSelectedItem().toString();

        double price;
        try {
            price = Double.parseDouble(edtPrice.getText().toString().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            price = -1;
        }

        if (title.isEmpty()) {
            edtTitle.setError(getString(R.string.err_title));
        } else if (description.isEmpty()) {
            edtDescription.setError(getString(R.string.err_description));
        } else if (condition == null) {
            Toast.makeText(this, R.string.err_condition, Toast.LENGTH_SHORT).show();
        } else if (price <= 0) {
            edtPrice.setError(getString(R.string.err_price));
        } else if (editing != null) {
            editing.title = title;
            editing.description = description;
            editing.condition = condition;
            editing.category = category;
            editing.price = price;
            editing.negotiable = chkNegotiable.isChecked();
            Toast.makeText(this, R.string.ad_updated, Toast.LENGTH_SHORT).show();
            finish();
        } else {
            DataStore store = DataStore.get();
            String seller = userName != null ? userName : "Moi";
            String since = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
            store.products.add(0, new Product(store.nextId(), title, price, condition, category,
                    description, seller, since, chkNegotiable.isChecked(), Categories.imageFor(category)));

            Intent intent = new Intent(this, HomeActivity.class);
            intent.putExtra("newTitle", title);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        }
    }
}
