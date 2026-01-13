package com.example.pt6;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MyRecyclerViewAdapter extends RecyclerView.Adapter<MyRecyclerViewAdapter.ViewHolder> {

    private List<Equip> datos;
    private Context context;
    private String currentLeagueCode; // Necesitamos esto para pasarlo al detalle

    public MyRecyclerViewAdapter(Context context, List<Equip> datos, String currentLeagueCode) {
        this.context = context;
        this.datos = datos;
        this.currentLeagueCode = currentLeagueCode;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflamos el diseño de cada fila.
        // Puedes usar 'android.R.layout.simple_list_item_1' si no tienes un layout propio 'view_holder.xml'
        View view = LayoutInflater.from(parent.getContext()).inflate(android.R.layout.simple_list_item_1, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        // Ponemos el nombre del equipo en el texto
        holder.texto.setText(datos.get(position).getNom());
    }

    @Override
    public int getItemCount() {
        return datos.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView texto;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            texto = itemView.findViewById(android.R.id.text1); // ID por defecto de simple_list_item_1

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // AL CLICAR UNA FILA:
                    Equip equipoSeleccionado = datos.get(getAdapterPosition());

                    Intent intent = new Intent(context, DetallEquipActivity.class);
                    // Pasamos datos al detalle
                    intent.putExtra("CODI_LLIGA", currentLeagueCode); // ej: NBA
                    intent.putExtra("CODI_EQUIP", equipoSeleccionado.getCodi()); // ej: lakers

                    context.startActivity(intent);
                }
            });
        }
    }
}