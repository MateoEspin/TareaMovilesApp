package com.mateoespin.tareamoviles;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ContactAddActivity extends AppCompatActivity {

    EditText edtName, edtPhone, edtEmail, edtCompany;
    Button btnSave, btnBackMenu;

    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_add);

        edtName = findViewById(R.id.edtName);
        edtPhone = findViewById(R.id.edtPhone);
        edtEmail = findViewById(R.id.edtEmail);
        edtCompany = findViewById(R.id.edtCompany);

        btnSave = findViewById(R.id.btnSave);
        btnBackMenu = findViewById(R.id.btnBackMenu);

        dbHelper = new DBHelper(this);

        // Guardar contacto
        btnSave.setOnClickListener(v -> {

            String name = edtName.getText().toString();
            String phone = edtPhone.getText().toString();
            String email = edtEmail.getText().toString();
            String company = edtCompany.getText().toString();

            if (name.isEmpty() || phone.isEmpty() || email.isEmpty()) {


                Toast.makeText(this,
                        "Nombre, teléfono y email son obligatorios",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            boolean saved = dbHelper.insertContact(
                    name, phone, email, company
            );

            if (saved) {

                Toast.makeText(this,
                        "Contacto guardado",
                        Toast.LENGTH_SHORT).show();

                edtName.setText("");
                edtPhone.setText("");
                edtEmail.setText("");
                edtCompany.setText("");

            } else {

                Toast.makeText(this,
                        "Error al guardar",
                        Toast.LENGTH_SHORT).show();
            }

        });

        // Volver al menú
        btnBackMenu.setOnClickListener(v -> {
            finish();
        });

    }
}
