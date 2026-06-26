package com.controlclientes.offline;

import android.content.*;
import android.database.Cursor;
import android.database.sqlite.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class DbHelper extends SQLiteOpenHelper {
    public DbHelper(Context c){ super(c, "control_clientes.db", null, 1); }
    public void onCreate(SQLiteDatabase db){
        db.execSQL("CREATE TABLE reportes(id INTEGER PRIMARY KEY AUTOINCREMENT, fecha TEXT, vendedor TEXT, ruta TEXT, supervisor TEXT, hora TEXT)");
        db.execSQL("CREATE TABLE clientes(id INTEGER PRIMARY KEY AUTOINCREMENT, reporte_id INTEGER, cliente TEXT, ubicacion TEXT, comentario TEXT, gps TEXT, foto TEXT)");
    }
    public void onUpgrade(SQLiteDatabase db,int o,int n){}
    public long crearReporte(String fecha,String vendedor,String ruta,String supervisor){
        ContentValues v=new ContentValues();
        v.put("fecha",fecha);v.put("vendedor",vendedor);v.put("ruta",ruta);v.put("supervisor",supervisor);
        v.put("hora",new SimpleDateFormat("HH:mm",Locale.getDefault()).format(new Date()));
        return getWritableDatabase().insert("reportes",null,v);
    }
    public void agregarCliente(long rid,String cliente,String ubicacion,String comentario,String gps,String foto){
        ContentValues v=new ContentValues(); v.put("reporte_id",rid);v.put("cliente",cliente);v.put("ubicacion",ubicacion);v.put("comentario",comentario);v.put("gps",gps);v.put("foto",foto);
        getWritableDatabase().insert("clientes",null,v);
    }
    public Cursor reportes(){ return getReadableDatabase().rawQuery("SELECT * FROM reportes ORDER BY id DESC",null); }
    public Cursor clientes(long rid){ return getReadableDatabase().rawQuery("SELECT * FROM clientes WHERE reporte_id=?",new String[]{String.valueOf(rid)}); }
}
