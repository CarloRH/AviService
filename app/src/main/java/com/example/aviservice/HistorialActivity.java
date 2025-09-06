package com.example.aviservice;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class HistorialActivity extends AppCompatActivity {
    private RecyclerView rvHistorial;
    private HistorialAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historial);

        rvHistorial = findViewById(R.id.rvHistorial);
        rvHistorial.setLayoutManager(new LinearLayoutManager(this));

        UsuarioDAO dao = new UsuarioDAO(this);
        dao.open();
        List<Usuario> usuarios = dao.obtenerTodos();
        dao.close();

        adapter = new HistorialAdapter(usuarios);
        rvHistorial.setAdapter(adapter);
    }
}

