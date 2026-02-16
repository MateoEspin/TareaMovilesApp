package com.mateoespin.tareamoviles;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "ContactsDB.db";
    private static final int DB_VERSION = 1;

    public static final String TABLE_NAME = "contacts";

    public static final String COL_ID = "id";
    public static final String COL_NAME = "name";
    public static final String COL_PHONE = "phone";
    public static final String COL_EMAIL = "email";
    public static final String COL_COMPANY = "company";

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String createTable =
                "CREATE TABLE " + TABLE_NAME + " (" +
                        COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        COL_NAME + " TEXT, " +
                        COL_PHONE + " TEXT, " +
                        COL_EMAIL + " TEXT, " +
                        COL_COMPANY + " TEXT )";

        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // ===============================
    // INSERTAR CONTACTO
    // ===============================
    public boolean insertContact(String name, String phone,
                                 String email, String company) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_NAME, name);
        values.put(COL_PHONE, phone);
        values.put(COL_EMAIL, email);
        values.put(COL_COMPANY, company);

        long result = db.insert(TABLE_NAME, null, values);

        return result != -1; // true si guardó bien
    }

    // ===============================
    // OBTENER TODOS LOS CONTACTOS
    // ===============================
    public ArrayList<String> getAllContacts() {

        ArrayList<String> list = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_NAME,
                null
        );

        if (cursor.moveToFirst()) {

            do {

                String name = cursor.getString(1);
                String phone = cursor.getString(2);
                String email = cursor.getString(3);
                String company = cursor.getString(4);

                String contact =
                        "Nombre: " + name +
                                "\nTel: " + phone +
                                "\nEmail: " + email +
                                "\nEmpresa: " + company;

                list.add(contact);

            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return list;
    }
    // ===============================
// BUSCAR CONTACTOS
// ===============================
    public ArrayList<String> searchContacts(String text) {

        ArrayList<String> list = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_NAME +
                        " WHERE " + COL_NAME + " LIKE ?",
                new String[]{"%" + text + "%"}
        );

        if (cursor.moveToFirst()) {

            do {

                String name = cursor.getString(1);
                String phone = cursor.getString(2);
                String email = cursor.getString(3);
                String company = cursor.getString(4);

                String contact =
                        "Nombre: " + name +
                                "\nTel: " + phone +
                                "\nEmail: " + email +
                                "\nEmpresa: " + company;

                list.add(contact);

            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return list;
    }
    // ===============================
// ELIMINAR CONTACTO POR ID
// ===============================
    public boolean deleteContactByName(String name) {

        SQLiteDatabase db = this.getWritableDatabase();

        int result = db.delete(
                TABLE_NAME,
                COL_NAME + "=?",
                new String[]{name}
        );

        return result > 0; // true si borró algo
    }
    // ===============================
// ACTUALIZAR CONTACTO
// ===============================
    public boolean updateContact(String oldName,
                                 String newName,
                                 String phone,
                                 String email,
                                 String company) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_NAME, newName);
        values.put(COL_PHONE, phone);
        values.put(COL_EMAIL, email);
        values.put(COL_COMPANY, company);

        int result = db.update(
                TABLE_NAME,
                values,
                COL_NAME + "=?",
                new String[]{oldName}
        );

        return result > 0; // true si actualizó
    }

}

