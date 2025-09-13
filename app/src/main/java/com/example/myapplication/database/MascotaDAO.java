package com.example.myapplication.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.myapplication.models.Mascota;
import java.util.ArrayList;

public class MascotaDAO {

    private DBHelper dbHelper;

    public MascotaDAO(Context context) {
        dbHelper = new DBHelper(context);
    }

    public void insertarMascota(Mascota mascota) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues valores = new ContentValues();
        valores.put(DBHelper.COLUMN_NOMBRE, mascota.getNombre());
        valores.put(DBHelper.COLUMN_TIPO, mascota.getTipo());
        db.insert(DBHelper.TABLE_MASCOTAS, null, valores);
        db.close();
    }

    public ArrayList<Mascota> obtenerMascotas() {
        ArrayList<Mascota> lista = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + DBHelper.TABLE_MASCOTAS, null);

        if (cursor.moveToFirst()) {
            do {
                Mascota mascota = new Mascota(
                        cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_NOMBRE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_TIPO))
                );
                lista.add(mascota);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }
}
