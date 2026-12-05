/* 
* Projet       : ReUse 
* Fichier      : LoginActivity.java 
* Description  : Interface de l'écran de connexion 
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

public class LoginActivity extends AppCompatActivity {
    private EditText edtEmail;
    private EditText edtPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(android.graphics.Color.parseColor("#F5F6FB")));
        setContentView(R.layout.activity_login);

        edtEmail = findViewById(R.id.edtEmail);
        edtPassword = findViewById(R.id.edtPassword);
        Button btnLogin = findViewById(R.id.btnLogin);
        TextView txtCreate = findViewById(R.id.txtCreateAccount);

        prefillEmail(getIntent());

        btnLogin.setOnClickListener(v -> attemptLogin());
        txtCreate.setOnClickListener(v ->
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class)));
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        prefillEmail(intent);
    }

    /** Pré-remplit le champ e-mail avec la valeur reçue de RegisterActivity. */
    private void prefillEmail(Intent intent) {
        String email = intent.getStringExtra("email");
        if (email != null) {
            edtEmail.setText(email);
            edtPassword.requestFocus();
        }
    }

    private void attemptLogin() {
        String email = edtEmail.getText().toString().trim();
        String password = edtPassword.getText().toString();

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            edtEmail.setError(getString(R.string.login_error_email));
            return;
        }
        if (password.length() < 5) {
            edtPassword.setError(getString(R.string.login_error_password));
            return;
        }
        User user = DataStore.get().authenticate(email, password);
        if (user == null) {
            Toast.makeText(this, R.string.login_error_credentials, Toast.LENGTH_SHORT).show();
            return;
        }
        DataStore.get().currentUser = user;
        Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
        intent.putExtra("userName", user.name);
        startActivity(intent);
        finish();
    }
}
