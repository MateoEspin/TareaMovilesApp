package com.mateoespin.tareamoviles;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ContactEditActivity extends AppCompatActivity {

    EditText edtName, edtPhone, edtEmail, edtCompany;
    Button btnUpdate, btnBackMenu;

    DBHelper dbHelper;
    String oldName; // Para saber qué contacto editar

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_edit);

        edtName = findViewById(R.id.edtEditName);
        edtPhone = findViewById(R.id.edtEditPhone);
        edtEmail = findViewById(R.id.edtEditEmail);
        edtCompany = findViewById(R.id.edtEditCompany);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnBackMenu = findViewById(R.id.btnBackMenu);

        dbHelper = new DBHelper(this);

        // Recibir datos desde la lista
        oldName = getIntent().getStringExtra("name");
        String phone = getIntent().getStringExtra("phone");
        String email = getIntent().getStringExtra("email");
        String company = getIntent().getStringExtra("company");

        edtName.setText(oldName);
        edtPhone.setText(phone);
        edtEmail.setText(email);
        edtCompany.setText(company);

        // Actualizar
        btnUpdate.setOnClickListener(v -> {

            String newName = edtName.getText().toString();
            String newPhone = edtPhone.getText().toString();
            String newEmail = edtEmail.getText().toString();
            String newCompany = edtCompany.getText().toString();

            if(newName.isEmpty() || newPhone.isEmpty()){
                Toast.makeText(this, "Nombre y teléfono obligatorios", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean updated = dbHelper.updateContact(
                    oldName, newName, newPhone, newEmail, newCompany
            );

            if(updated){
                Toast.makeText(this, "Contacto actualizado", Toast.LENGTH_SHORT).show();
                finish();
            }else{
                Toast.makeText(this, "Error al actualizar", Toast.LENGTH_SHORT).show();
            }

        });

        btnBackMenu.setOnClickListener(v -> finish());
    }
}
