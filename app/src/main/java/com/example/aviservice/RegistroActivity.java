package com.example.aviservice;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Toast;
import android.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class RegistroActivity extends AppCompatActivity {
    private EditText etNacionalidad, etNombre, etEdad;
    private Spinner spSexo;
    private Button btnRegistrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        etNacionalidad = findViewById(R.id.etNacionalidad);
        etNombre = findViewById(R.id.etNombre);
        etEdad = findViewById(R.id.etEdad);
        spSexo = findViewById(R.id.spSexo);
        btnRegistrar = findViewById(R.id.btnRegistrar);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                new String[]{"Masculino", "Femenino", "Otro"});
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spSexo.setAdapter(adapter);

        btnRegistrar.setOnClickListener(v -> registrarUsuario());
    }

    private void registrarUsuario() {
        String nacionalidad = etNacionalidad.getText().toString().trim();
        String nombre = etNombre.getText().toString().trim();
        String edadStr = etEdad.getText().toString().trim();
        String sexo = spSexo.getSelectedItem().toString();

        if (nacionalidad.isEmpty() || nombre.isEmpty() || edadStr.isEmpty()) {
            Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }
        int edad;
        try {
            edad = Integer.parseInt(edadStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Edad debe ser un número válido", Toast.LENGTH_SHORT).show();
            return;
        }
        if (edad < 1 || edad > 100) {
            Toast.makeText(this, "Edad debe estar entre 1 y 100", Toast.LENGTH_SHORT).show();
            return;
        }

        long tiempoProcesamiento = ProcesadorAcceso.simularTiempoProcesamiento();
        boolean accesoPermitido = ProcesadorAcceso.determinarAcceso(nacionalidad);
        long timestamp = System.currentTimeMillis();

        Usuario usuario = new Usuario(nacionalidad, nombre, edad, sexo, tiempoProcesamiento, accesoPermitido, timestamp);
        UsuarioDAO dao = new UsuarioDAO(this);
        dao.open();
        dao.insertarUsuario(usuario);
        dao.close();

        if (!accesoPermitido) {
            new AlertDialog.Builder(this)
                .setTitle("Acceso Denegado")
                .setMessage("El usuario no tiene permitido el acceso al país.")
                .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                .show();
        } else {
            Toast.makeText(this, "Usuario registrado y acceso permitido", Toast.LENGTH_SHORT).show();
            finish();
        }
    }
}
