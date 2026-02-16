package com.mateoespin.tareamoviles;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtUser, edtPass;
    Button btnLogin;

    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Inicializar preferencias
        prefs = getSharedPreferences("login", MODE_PRIVATE);

        // Ver si ya está logueado
        boolean logged = prefs.getBoolean("logged", false);

        if (logged) {
            startActivity(new Intent(this, MenuActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_main);

        edtUser = findViewById(R.id.edtUser);
        edtPass = findViewById(R.id.edtPass);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {

            String user = edtUser.getText().toString();
            String pass = edtPass.getText().toString();

            if (user.equals("admin") && pass.equals("1234")) {

                // Guardar sesión
                prefs.edit().putBoolean("logged", true).apply();

                Toast.makeText(this, "Bienvenido", Toast.LENGTH_SHORT).show();

                startActivity(new Intent(this, MenuActivity.class));
                finish();

            } else {

                Toast.makeText(this,
                        "Usuario o contraseña incorrectos",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
