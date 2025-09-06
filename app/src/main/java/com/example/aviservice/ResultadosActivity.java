package com.example.aviservice;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class ResultadosActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultados);

        TextView tvResultado = findViewById(R.id.tvResultado);
        Button btnVolver = findViewById(R.id.btnVolver);

        // Recibe datos del intent
        boolean accesoPermitido = getIntent().getBooleanExtra("accesoPermitido", false);
        long tiempoProcesamiento = getIntent().getLongExtra("tiempoProcesamiento", 0);

        String resultado = accesoPermitido ? "Acceso permitido al país" : "Acceso denegado al país";
        resultado += "\nTiempo de procesamiento: " + tiempoProcesamiento + " ms";
        tvResultado.setText(resultado);

        btnVolver.setOnClickListener(v -> finish());
    }
}

