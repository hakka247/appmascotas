package com.example.myapplication.activities;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RecyclerView;
import android.widget.Spinner;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;


public class MascotaActivity extends AppCompatActivity {

    EditText etNombre;
    Spinner spnTipo;
    Button btnGuardar;
    RecyclerView recyclerMascotas;

    ArrayList<Mascota> listaMascotas;
    MascotaAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.mascota_activity);

        etNombre = findViewById(R.id.txt_mascotas);
        spnTipo = findViewById(R.id.snp_gestionmascota);
        btnGuardar = findViewById(R.id.btn_gestionmascota);
        recyclerMascotas = findViewById(R.id.recyclerMascotas);

        // Spinner con tipos de mascotas
        String[] tipos = {"Perro", "Gato", "Ave", "Otro"};
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, tipos);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnTipo.setAdapter(spinnerAdapter);

        // RecyclerView
        listaMascotas = new ArrayList<>();
        adapter = new MascotaAdapter(listaMascotas);
        recyclerMascotas.setLayoutManager(new LinearLayoutManager(this));
        recyclerMascotas.setAdapter(adapter);

        // Botón Guardar
        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = etNombre.getText().toString();
                String tipo = spnTipo.getSelectedItem().toString();

                if (!nombre.isEmpty()) {
                    listaMascotas.add(new Mascota(nombre, tipo));
                    adapter.notifyItemInserted(listaMascotas.size() - 1);
                    etNombre.setText(""); // limpiar campo
                }
            }
        });
    }
}
