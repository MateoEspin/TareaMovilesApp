package com.mateoespin.tareamoviles;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    Button btnAdd, btnList, btnSearch, btnExit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        btnAdd = findViewById(R.id.btnAdd);
        btnList = findViewById(R.id.btnList);
        btnSearch = findViewById(R.id.btnSearch);
        btnExit = findViewById(R.id.btnExit);

        // Agregar contacto
        btnAdd.setOnClickListener(v -> {
            Intent i = new Intent(MenuActivity.this, ContactAddActivity.class);
            startActivity(i);
        });

        // Ver contactos
        btnList.setOnClickListener(v -> {
            Intent i = new Intent(MenuActivity.this, ContactListActivity.class);
            startActivity(i);
        });

        // Buscar contacto
        btnSearch.setOnClickListener(v -> {
            Intent i = new Intent(MenuActivity.this, ContactSearchActivity.class);
            startActivity(i);
        });

        // Salir
        btnExit.setOnClickListener(v -> {

            new android.app.AlertDialog.Builder(this)
                    .setTitle("Salir")
                    .setMessage("¿Deseas cerrar sesión?")
                    .setPositiveButton("Sí", (d, w) -> {

                        // Borrar sesión
                        getSharedPreferences("login", MODE_PRIVATE)
                                .edit()
                                .putBoolean("logged", false)
                                .apply();

                        Intent i = new Intent(MenuActivity.this, MainActivity.class);

                        i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK |
                                Intent.FLAG_ACTIVITY_CLEAR_TASK);

                        startActivity(i);
                        finish();
                    })
                    .setNegativeButton("No", null)
                    .show();
        });
    }
}

