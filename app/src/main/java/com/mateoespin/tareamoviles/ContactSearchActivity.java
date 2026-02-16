package com.mateoespin.tareamoviles;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ContactSearchActivity extends AppCompatActivity {

    EditText edtSearch;
    Button btnSearch, btnBackMenu;
    ListView listView;

    DBHelper dbHelper;
    ArrayAdapter<String> adapter;
    ArrayList<String> resultList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_search);

        edtSearch = findViewById(R.id.edtSearch);
        btnSearch = findViewById(R.id.btnSearch);
        btnBackMenu = findViewById(R.id.btnBackMenu);
        listView = findViewById(R.id.listContacts);

        dbHelper = new DBHelper(this);

        // BUSCAR
        btnSearch.setOnClickListener(v -> {

            String text = edtSearch.getText().toString();

            resultList = dbHelper.searchContacts(text);

            adapter = new ArrayAdapter<>(
                    this,
                    android.R.layout.simple_list_item_1,
                    resultList
            );

            listView.setAdapter(adapter);
        });

        // VOLVER AL MENÚ
        btnBackMenu.setOnClickListener(v -> {
            finish();
        });
    }
}
