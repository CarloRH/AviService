package com.example.aviservice;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class HistorialAdapter extends RecyclerView.Adapter<HistorialAdapter.ViewHolder> {
    private List<Usuario> usuarios;

    public HistorialAdapter(List<Usuario> usuarios) {
        this.usuarios = usuarios;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_usuario, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Usuario usuario = usuarios.get(position);
        holder.tvNombre.setText(usuario.getNombre());
        holder.tvNacionalidad.setText("Nacionalidad: " + usuario.getNacionalidad());
        holder.tvEdad.setText("Edad: " + usuario.getEdad());
        holder.tvSexo.setText("Sexo: " + usuario.getSexo());
        holder.tvAcceso.setText(usuario.isAccesoPermitido() ? "Acceso: Permitido" : "Acceso: Denegado");
        holder.tvTiempo.setText("Tiempo: " + usuario.getTiempoProcesamiento() + " ms");
    }

    @Override
    public int getItemCount() {
        return usuarios.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvNacionalidad, tvEdad, tvSexo, tvAcceso, tvTiempo;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvNacionalidad = itemView.findViewById(R.id.tvNacionalidad);
            tvEdad = itemView.findViewById(R.id.tvEdad);
            tvSexo = itemView.findViewById(R.id.tvSexo);
            tvAcceso = itemView.findViewById(R.id.tvAcceso);
            tvTiempo = itemView.findViewById(R.id.tvTiempo);
        }
    }
}

