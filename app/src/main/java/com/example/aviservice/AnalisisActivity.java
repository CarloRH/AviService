package com.example.aviservice;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;
import java.util.Map;

public class AnalisisActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_analisis);

        TextView tvPromedioNacionalidad = findViewById(R.id.tvPromedioNacionalidad);
        TextView tvCorrelacionNombreTiempo = findViewById(R.id.tvCorrelacionNombreTiempo);
        TextView tvDistribucionEdad = findViewById(R.id.tvDistribucionEdad);
        TextView tvMenorTiempo = findViewById(R.id.tvMenorTiempo);

        UsuarioDAO dao = new UsuarioDAO(this);
        dao.open();
        List<Usuario> usuarios = dao.obtenerTodos();
        dao.close();

        // Promedio de tiempos por nacionalidad
        Map<String, Double> promedioNac = AnalizadorPatrones.promedioTiemposPorNacionalidad(usuarios);
        StringBuilder sbPromedio = new StringBuilder("Promedio de tiempos por nacionalidad:\n");
        for (String nac : promedioNac.keySet()) {
            sbPromedio.append(nac).append(": ").append(String.format("%.2f ms", promedioNac.get(nac))).append("\n");
        }
        tvPromedioNacionalidad.setText(sbPromedio.toString());

        // Correlación entre longitud del nombre y tiempo de procesamiento
        double correlacion = AnalizadorPatrones.correlacionNombreTiempo(usuarios);
        tvCorrelacionNombreTiempo.setText("Correlación nombre-tiempo: " + String.format("%.2f", correlacion));

        // Distribución por grupos de edad
        Map<String, Integer> distribucionEdad = AnalizadorPatrones.distribucionPorEdad(usuarios);
        StringBuilder sbEdad = new StringBuilder("Distribución por grupos de edad:\n");
        for (String grupo : distribucionEdad.keySet()) {
            sbEdad.append(grupo).append(": ").append(distribucionEdad.get(grupo)).append("\n");
        }
        tvDistribucionEdad.setText(sbEdad.toString());

        // Usuario con menor tiempo de procesamiento
        Usuario menor = AnalizadorPatrones.usuarioMenorTiempo(usuarios);
        if (menor != null) {
            tvMenorTiempo.setText("Usuario con menor tiempo: " + menor.getNombre() + " (" + menor.getTiempoProcesamiento() + " ms)");
        } else {
            tvMenorTiempo.setText("No hay registros");
        }
    }
}

