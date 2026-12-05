/* 
* Projet       : ReUse 
* Fichier      : RegisterActivity.java 
* Description  : Interface de l'écran d'inscription 
* Responsable(s) : 
*   - BAHADDOU Idar 
*/

package com.example.reuse.ui;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.example.reuse.R;
import com.example.reuse.data.DataStore;
import com.example.reuse.model.User;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(android.graphics.Color.parseColor("#F5F6FB")));
        setContentView(R.layout.activity_register);

        EditText edtName = findViewById(R.id.edtName);
        EditText edtEmail = findViewById(R.id.edtEmail);
        EditText edtPassword = findViewById(R.id.edtPassword);
        EditText edtCity = findViewById(R.id.edtCity);
        Button btnRegister = findViewById(R.id.btnRegister);
        TextView txtGoLogin = findViewById(R.id.txtGoLogin);

        txtGoLogin.setOnClickListener(v -> finish());

        btnRegister.setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();
            String password = edtPassword.getText().toString();
            String city = edtCity.getText().toString().trim();

            if (name.isEmpty()) {
                edtName.setError(getString(R.string.register_error_name));
            } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                edtEmail.setError(getString(R.string.login_error_email));
            } else if (password.length() < 5) {
                edtPassword.setError(getString(R.string.login_error_password));
            } else if (city.isEmpty()) {
                edtCity.setError(getString(R.string.register_error_city));
            } else if (DataStore.get().emailExists(email)) {
                edtEmail.setError(getString(R.string.register_error_exists));
            } else {
                DataStore.get().users.add(new User(name, email, password, city));
                Toast.makeText(this, R.string.register_success, Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
                intent.putExtra("email", email);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish();
            }
        });
    }
}
