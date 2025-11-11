package com.example.ap_lista_11_11_2025;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class AddRolActivity extends AppCompatActivity {

    EditText edtNombreRol;
    EditText edtDescripcionRol;
    Button btnGuardarRol;
    ListView lvRoles;
    DBSalar db;
    ArrayAdapter<Rol> adapter;
    ArrayList<Rol> listaRoles;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_rol);

        edtNombreRol= findViewById(R.id.etNombreRol);
        edtDescripcionRol=findViewById(R.id.etDescripcionRol);
        lvRoles=findViewById(R.id.lvRoles);
        btnGuardarRol = findViewById(R.id.btnBuscarRol);

        db = new DBSalar(this);
        cargarRoles();

        btnGuardarRol.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v){
                String nombre = edtNombreRol.getText().toString().trim();
                String descripcion = edtDescripcionRol.getText().toString().trim();
                if (nombre.isEmpty()) {
                    edtNombreRol.setError("Ingrese el nombre del rol");
                    return;
                }
                if (descripcion.isEmpty()) {
                    edtDescripcionRol.setError("Ingrese la descripción");
                    return;
                }
                boolean exito = db.insertarRol(nombre, descripcion);
                if (exito) {
                    Toast.makeText(AddRolActivity.this, "Rol guardado", Toast.LENGTH_SHORT).show();
                    cargarRoles();
                    edtNombreRol.setText("");
                    edtDescripcionRol.setText("");
                } else {
                    Toast.makeText(AddRolActivity.this, "Error al guardar", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
    private void cargarRoles(){
        listaRoles = db.obtenerRoles();
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                listaRoles);
        lvRoles.setAdapter(adapter);
    }
}
