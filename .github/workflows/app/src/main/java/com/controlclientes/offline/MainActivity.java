package com.controlclientes.offline;

import android.Manifest;import android.app.*;import android.os.*;import android.content.*;import android.content.pm.PackageManager;import android.graphics.Color;import android.location.*;import android.provider.MediaStore;import android.view.*;import android.widget.*;import java.text.*;import java.util.*;

public class MainActivity extends Activity{
    LinearLayout lista; EditText fecha,vendedor,ruta,supervisor; ArrayList<View> bloques=new ArrayList<>(); String ultimoGps=""; DbHelper db;
    public void onCreate(Bundle b){super.onCreate(b); db=new DbHelper(this); requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION,Manifest.permission.CAMERA},5); construir();}
    TextView label(String s){ TextView t=new TextView(this); t.setText(s); t.setTextSize(15); t.setTextColor(Color.rgb(30,30,30)); t.setPadding(0,14,0,4); return t; }
    EditText input(String hint){ EditText e=new EditText(this); e.setHint(hint); e.setSingleLine(false); e.setBackgroundColor(Color.WHITE); e.setPadding(20,10,20,10); return e; }
    Button btn(String s){ Button b=new Button(this); b.setText(s); return b; }
    public void construir(){
        ScrollView sc=new ScrollView(this); LinearLayout root=new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setPadding(28,28,28,28); root.setBackgroundColor(Color.rgb(245,247,250)); sc.addView(root);
        TextView title=new TextView(this); title.setText("CONTROL DE CLIENTES VISITADOS"); title.setTextSize(22); title.setTextColor(Color.rgb(29,78,216)); title.setGravity(Gravity.CENTER); title.setPadding(0,10,0,20); root.addView(title);
        fecha=input("Fecha"); fecha.setText(new SimpleDateFormat("dd/MM/yyyy",Locale.getDefault()).format(new Date())); vendedor=input("Nombre del vendedor"); ruta=input("Ruta"); supervisor=input("Supervisor");
        root.addView(label("Fecha"));root.addView(fecha);root.addView(label("Vendedor"));root.addView(vendedor);root.addView(label("Ruta"));root.addView(ruta);root.addView(label("Supervisor"));root.addView(supervisor);
        lista=new LinearLayout(this); lista.setOrientation(LinearLayout.VERTICAL); root.addView(lista); agregarBloque();
        Button add=btn("+ Agregar cliente"); add.setOnClickListener(v->agregarBloque()); root.addView(add);
        Button gps=btn("Obtener GPS"); gps.setOnClickListener(v->obtenerGps()); root.addView(gps);
        Button guardar=btn("Guardar reporte offline"); guardar.setOnClickListener(v->guardar()); root.addView(guardar);
        Button rep=btn("Ver reportes / Exportar PDF o Imagen"); rep.setOnClickListener(v->startActivity(new Intent(this,ReportesActivity.class))); root.addView(rep);
        setContentView(sc);
    }
    public void agregarBloque(){
        LinearLayout box=new LinearLayout(this); box.setOrientation(LinearLayout.VERTICAL); box.setPadding(18,18,18,18); box.setBackgroundColor(Color.WHITE);
        TextView h=label("Cliente " + (bloques.size()+1)); h.setTextSize(18); h.setTextColor(Color.rgb(29,78,216)); box.addView(h);
        EditText c=input("Cliente"); EditText u=input("Ubicación"); EditText com=input("Comentario"); com.setMinLines(3);
        box.addView(label("Cliente"));box.addView(c);box.addView(label("Ubicación"));box.addView(u);box.addView(label("Comentario"));box.addView(com);
        box.setTag(new EditText[]{c,u,com}); lista.addView(box); bloques.add(box);
    }
    public void obtenerGps(){
        try{ LocationManager lm=(LocationManager)getSystemService(LOCATION_SERVICE); if(checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION)!=PackageManager.PERMISSION_GRANTED){toast("Permiso GPS no autorizado");return;} Location l=lm.getLastKnownLocation(LocationManager.GPS_PROVIDER); if(l==null) l=lm.getLastKnownLocation(LocationManager.NETWORK_PROVIDER); if(l!=null){ultimoGps=l.getLatitude()+","+l.getLongitude();toast("GPS guardado: "+ultimoGps);} else toast("No se pudo obtener GPS todavía"); }catch(Exception e){toast("GPS no disponible");}
    }
    public void guardar(){
        if(vendedor.getText().toString().trim().isEmpty()){toast("Digite el vendedor");return;} long rid=db.crearReporte(fecha.getText().toString(),vendedor.getText().toString(),ruta.getText().toString(),supervisor.getText().toString());
        for(View v:bloques){ EditText[] a=(EditText[])v.getTag(); if(!a[0].getText().toString().trim().isEmpty()) db.agregarCliente(rid,a[0].getText().toString(),a[1].getText().toString(),a[2].getText().toString(),ultimoGps,""); }
        toast("Reporte guardado sin internet"); startActivity(new Intent(this,ReportesActivity.class));
    }
    void toast(String s){Toast.makeText(this,s,Toast.LENGTH_LONG).show();}
}
