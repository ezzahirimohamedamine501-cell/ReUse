/*
 * Projet : ReUse
 * Fichier : ProfileActivity.java
 * Description : Profil utilisateur : modification des informations et déconnexion (AlertDialog)
 * Responsable(s) :
 * - EZZAHIRI Mohamed Amine
 */
package com.example.reuse.ui;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

import com.example.reuse.R;
import com.example.reuse.data.DataStore;
import com.example.reuse.model.User;
import com.example.reuse.util.BottomNav;

public class ProfileActivity extends BaseActivity {
    private EditText edtName;
    private EditText edtEmail;
    private EditText edtCity;
    private TextView txtProfileName;
    private User user;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);
        enableUp();

        user = DataStore.get().currentUser;
        edtName = findViewById(R.id.edtName);
        edtEmail = findViewById(R.id.edtEmail);
        edtCity = findViewById(R.id.edtCity);
        txtProfileName = findViewById(R.id.txtProfileName);
        Button btnSave = findViewById(R.id.btnSave);
        Button btnLogout = findViewById(R.id.btnLogout);

        if (user != null) {
            edtName.setText(user.name);
            edtEmail.setText(user.email);
            edtCity.setText(user.city);
            txtProfileName.setText(user.name);
        }

        btnSave.setOnClickListener(v -> save());
        btnLogout.setOnClickListener(v -> confirmLogout());

        BottomNav.setup(this, BottomNav.PROFILE);
    }

    private void save() {
        String name = edtName.getText().toString().trim();
        String email = edtEmail.getText().toString().trim();
        String city = edtCity.getText().toString().trim();

        if (name.isEmpty()) {
            edtName.setError(getString(R.string.register_error_name));
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            edtEmail.setError(getString(R.string.login_error_email));
        } else if (city.isEmpty()) {
            edtCity.setError(getString(R.string.register_error_city));
        } else if (user != null) {
            DataStore.get().renameSeller(user.name, name);
            user.name = name;
            user.email = email;
            user.city = city;
            txtProfileName.setText(name);
            Toast.makeText(this, R.string.profile_saved, Toast.LENGTH_SHORT).show();
        }
    }

    private void confirmLogout() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.logout_title)
                .setMessage(R.string.logout_message)
                .setPositiveButton(R.string.logout_confirm, (dialog, which) -> {
                    DataStore.get().currentUser = null;
                    Intent intent = new Intent(this, LoginActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }
}
