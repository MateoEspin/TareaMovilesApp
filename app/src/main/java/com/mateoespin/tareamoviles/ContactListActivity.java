package com.mateoespin.tareamoviles;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ContactListActivity extends AppCompatActivity {

    ListView listView;
    Button btnBackMenu;

    DBHelper dbHelper;
    ArrayAdapter<String> adapter;
    ArrayList<String> contactList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_list);

        listView = findViewById(R.id.listContacts);
        btnBackMenu = findViewById(R.id.btnBackMenu);

        dbHelper = new DBHelper(this);

        loadContacts();

        // BOTÓN VOLVER AL MENÚ
        btnBackMenu.setOnClickListener(v -> finish());

        // CLICK NORMAL → EDITAR
        listView.setOnItemClickListener((parent, view, position, id) -> {

            String selected = contactList.get(position);

            String[] parts = selected.split("\n");

            if (parts.length < 4) {
                Toast.makeText(this, "Error al leer contacto", Toast.LENGTH_SHORT).show();
                return;
            }

            String name = parts[0].replace("Nombre: ", "");
            String phone = parts[1].replace("Tel: ", "");
            String email = parts[2].replace("Email: ", "");
            String company = parts[3].replace("Empresa: ", "");

            Intent i = new Intent(this, ContactEditActivity.class);

            i.putExtra("name", name);
            i.putExtra("phone", phone);
            i.putExtra("email", email);
            i.putExtra("company", company);

            startActivity(i);
        });

        // CLICK LARGO → BORRAR
        listView.setOnItemLongClickListener((parent, view, position, id) -> {

            String selectedContact = contactList.get(position);

            String name = selectedContact.split("\n")[0]
                    .replace("Nombre: ", "");

            new AlertDialog.Builder(this)
                    .setTitle("Eliminar contacto")
                    .setMessage("¿Deseas eliminar este contacto?")
                    .setPositiveButton("Sí", (dialog, which) -> {

                        boolean deleted = dbHelper.deleteContactByName(name);

                        if (deleted) {
                            loadContacts();
                        }

                    })
                    .setNegativeButton("No", null)
                    .show();

            return true;
        });

    }

    // ===============================
    // CARGAR CONTACTOS
    // ===============================
    private void loadContacts() {

        contactList = dbHelper.getAllContacts();

        if(contactList.size() == 0){
            Toast.makeText(this,
                    "No hay contactos registrados",
                    Toast.LENGTH_SHORT).show();
        }

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                contactList
        );

        listView.setAdapter(adapter);
    }

    // Refrescar al volver de editar
    @Override
    protected void onResume() {
        super.onResume();
        loadContacts();
    }
}
