/*
 * Projet : ReUse
 * Fichier : PriceEstimatorActivity.java
 * Description : Estimation intelligente du prix de vente conseillé
 * Responsable(s) :
 * - EZZAHIRI Mohamed Amine
 */
package com.example.reuse.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;

import com.example.reuse.R;
import com.example.reuse.util.Format;

public class PriceEstimatorActivity extends BaseActivity {
    // Coefficients appliqués au prix neuf (même ordre que les tableaux de arrays.xml)
    private static final double[] CATEGORY_FACTOR = {1.00, 0.85, 0.95, 0.80, 0.70, 0.95, 0.90, 0.90};
    private static final double[] CONDITION_FACTOR = {0.90, 0.80, 0.70, 0.55};
    private static final double[] AGE_FACTOR = {0.90, 0.78, 0.65, 0.50};

    private Spinner spinCategory;
    private Spinner spinCondition;
    private Spinner spinAge;
    private EditText edtNewPrice;
    private View cardResult;
    private TextView txtSuggested;
    private double suggested = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_price_estimator);
        enableUp();

        spinCategory = findViewById(R.id.spinCategory);
        spinCondition = findViewById(R.id.spinCondition);
        spinAge = findViewById(R.id.spinAge);
        edtNewPrice = findViewById(R.id.edtNewPrice);
        cardResult = findViewById(R.id.cardResult);
        txtSuggested = findViewById(R.id.txtSuggested);
        Button btnEstimate = findViewById(R.id.btnEstimate);
        Button btnUse = findViewById(R.id.btnUsePrice);
        Button btnModify = findViewById(R.id.btnModify);
        final ScrollView scroll = (ScrollView) ((View) cardResult.getParent()).getParent();

        bindSpinner(spinCategory, R.array.categories_form);
        bindSpinner(spinCondition, R.array.conditions);
        bindSpinner(spinAge, R.array.ages);

        // Données reçues depuis AddProductActivity
        Format.select(spinCategory, getIntent().getStringExtra("category"));
        Format.select(spinCondition, getIntent().getStringExtra("condition"));

        btnEstimate.setOnClickListener(v -> estimate());

        btnUse.setOnClickListener(v -> {
            Intent data = new Intent();
            data.putExtra("suggestedPrice", suggested);
            setResult(RESULT_OK, data);
            finish();
        });

        btnModify.setOnClickListener(v -> {
            cardResult.setVisibility(View.GONE);
            scroll.smoothScrollTo(0, 0);
        });
    }

    private void bindSpinner(Spinner spinner, int arrayRes) {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                arrayRes, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    }

    private void estimate() {
        double newPrice;
        try {
            newPrice = Double.parseDouble(edtNewPrice.getText().toString().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            newPrice = -1;
        }
        if (newPrice <= 0) {
            edtNewPrice.setError(getString(R.string.est_error));
            return;
        }
        double raw = newPrice
                * CATEGORY_FACTOR[spinCategory.getSelectedItemPosition()]
                * CONDITION_FACTOR[spinCondition.getSelectedItemPosition()]
                * AGE_FACTOR[spinAge.getSelectedItemPosition()];
        suggested = Math.max(1, Math.round(raw / 5.0) * 5);   // arrondi au multiple de 5 €
        txtSuggested.setText(Format.price(suggested));
        cardResult.setVisibility(View.VISIBLE);
    }
}
