package com.example.triviasv;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    public static final String DBNAME = "TriviaSV.db";

    public DBHelper(Context context) {
        super(context, DBNAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL(
                "CREATE TABLE usuarios (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "correo TEXT UNIQUE," +
                        "password TEXT," +
                        "puntos INTEGER DEFAULT 0)"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db,
                          int oldVersion,
                          int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS usuarios");
        onCreate(db);
    }

    // REGISTRAR USUARIO
    public boolean insertarUsuario(String correo,
                                   String password) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put("correo", correo);
        values.put("password", password);
        values.put("puntos", 0);

        long result = db.insert(
                "usuarios",
                null,
                values
        );

        return result != -1;
    }

    // VERIFICAR SI EXISTE EL CORREO
    public boolean existeCorreo(String correo) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM usuarios WHERE correo=?",
                new String[]{correo}
        );

        return cursor.getCount() > 0;
    }

    // LOGIN
    public boolean verificarUsuario(String correo,
                                    String password) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM usuarios WHERE correo=? AND password=?",
                new String[]{correo, password}
        );

        return cursor.getCount() > 0;
    }

    // ACTUALIZAR PUNTOS
    public void actualizarPuntos(String correo,
                                 int puntos) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put("puntos", puntos);

        db.update(
                "usuarios",
                values,
                "correo=?",
                new String[]{correo}
        );
    }

    // OBTENER PUNTOS
    public int obtenerPuntos(String correo) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT puntos FROM usuarios WHERE correo=?",
                new String[]{correo}
        );

        if (cursor.moveToFirst()) {
            return cursor.getInt(0);
        }

        return 0;
    }

    // OBTENER CORREO
    public String obtenerCorreo(String correo) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT correo FROM usuarios WHERE correo=?",
                new String[]{correo}
        );

        if (cursor.moveToFirst()) {
            return cursor.getString(0);
        }

        return "";
    }
}

