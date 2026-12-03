/*
 * Projet : ReUse
 * Fichier : ContactSellerActivity.java
 * Description : Contact du vendeur et rendez-vous de remise (DatePickerDialog / TimePickerDialog)
 * Responsable(s) :
 * - AIT SAYD Saad
 */
package com.example.reuse.ui;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.reuse.R;
import com.example.reuse.util.Format;

import java.util.Calendar;
import java.util.Locale;

public class ContactSellerActivity extends BaseActivity {
    private TextView txtDate;
    private TextView txtTime;
    private boolean dateChosen = false;
    private boolean timeChosen = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_seller);
        enableUp();

        final String title = getIntent().getStringExtra("title");
        final double price = getIntent().getDoubleExtra("price", 0);
        final String seller = getIntent().getStringExtra("seller");

        ((TextView) findViewById(R.id.txtProduct)).setText(title);
        ((TextView) findViewById(R.id.txtProductPrice)).setText(Format.price(price));
        ((TextView) findViewById(R.id.txtSeller)).setText(getString(R.string.contact_seller_label, seller));

        final EditText edtMessage = findViewById(R.id.edtMessage);
        EditText edtOffer = findViewById(R.id.edtOffer);
        Button btnDate = findViewById(R.id.btnDate);
        Button btnTime = findViewById(R.id.btnTime);
        Button btnSend = findViewById(R.id.btnSend);
        txtDate = findViewById(R.id.txtDate);
        txtTime = findViewById(R.id.txtTime);

        btnDate.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            DatePickerDialog dialog = new DatePickerDialog(this, (view, year, month, day) -> {
                txtDate.setText(String.format(Locale.getDefault(), "%02d/%02d/%04d", day, month + 1, year));
                dateChosen = true;
            }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH));
            dialog.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);
            dialog.show();
        });

        btnTime.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new TimePickerDialog(this, (view, hour, minute) -> {
                txtTime.setText(String.format(Locale.getDefault(), "%02d:%02d", hour, minute));
                timeChosen = true;
            }, c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), true).show();
        });

        btnSend.setOnClickListener(v -> {
            if (edtMessage.getText().toString().trim().isEmpty()) {
                edtMessage.setError(getString(R.string.contact_error_message));
            } else if (!dateChosen || !timeChosen) {
                Toast.makeText(this, R.string.contact_error_date, Toast.LENGTH_SHORT).show();
            } else {
                // Retour à l'annonce avec un message de confirmation
                Intent data = new Intent();
                data.putExtra("confirmation", getString(R.string.contact_sent, seller,
                        txtDate.getText(), txtTime.getText()));
                setResult(RESULT_OK, data);
                finish();
            }
        });
    }
}
