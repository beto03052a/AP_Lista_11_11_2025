package com.example.ap_lista_11_11_2025;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;

public class DBSalar extends SQLiteOpenHelper {
    //Constructor de la clase
    public DBSalar (@Nullable Context context){

        //Invocar al constructor de la clase padre
        super(context, "Salar.db", null, 2);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("CREATE TABLE roles("+
                "id INTEGER PRIMARY KEY AUTOINCREMENT,"+
                "nombre TEXT UNIQUE NOT NULL,"+
                "descripcion TEXT)");

        db.execSQL("CREATE TABLE usuarios("+
                "id INTEGER PRIMARY KEY AUTOINCREMENT,"+
                "nombre TEXT,"+
                "apellido TEXT,"+
                "correo TEXT UNIQUE,"+
                "contrasena TEXT,"+
                "telefono TEXT,"+
                "fecha_nac TEXT,"+
                "verificado INTEGER DEFAULT 0,"+
                "id_rol INTEGER,"+
                "FOREIGN KEY(id_rol) REFERENCES roles(id))");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS usuarios");
        db.execSQL("DROP TABLE IF EXISTS roles");
        onCreate(db);
    }

    public boolean insertarUsuario(String nombre, String apellido, String correo, String contrasena, String telefono, String fecha_nac,String verificado,String id_rol){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues valores = new ContentValues();
        valores.put("nombre", nombre);
        valores.put("apellido", apellido);
        valores.put("correo", correo);
        valores.put("contrasena", contrasena);
        valores.put("telefono", telefono);
        valores.put("fecha_nac", fecha_nac);
        valores.put("nombre", nombre);

        long resultado = db.insert("usuarios", null, valores);
        db.close();
        return  resultado != -1;
    }

    public boolean insertarRol(String nombre, String descripcion){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombre", nombre);
        values.put("descripcion", descripcion);

        long resultado = db.insert("roles", null, values);
        return resultado != -1;
    }

    public boolean insertarRols(Rol rol){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues valores = new ContentValues();
        valores.put("nombre", rol.getNombre());
        valores.put("descripcion", rol.getDescripcion());
        long resultado = db.insert("roles", null, valores);
        db.close();
        return resultado != -1;
    }

    public ArrayList<Rol> obtenerRoles()
    {
        ArrayList<Rol> lista= new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM roles", null);
        if(cursor.moveToFirst()){
            do{
                Rol rol = new Rol();
                rol.setId(cursor.getInt(0));
                rol.setNombre(cursor.getString(1));
                rol.setDescripcion(cursor.getString(2));
                lista.add(rol);
            }while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }
}
