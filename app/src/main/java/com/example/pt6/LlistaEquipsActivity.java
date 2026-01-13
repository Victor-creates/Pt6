package com.example.pt6;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class LlistaEquipsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private List<Equip> listaEquipos = new ArrayList<>();
    private String codigoLliga;
    private String baseUrl = "https://www.vidalibarraquer.net/android/sports/";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_llista_equips);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        codigoLliga = getIntent().getStringExtra("LLIGA");

        recyclerView = findViewById(R.id.recyclerViewEquips);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Nos aseguramos de pasar el codigoLliga correctamente al adaptador
        MyRecyclerViewAdapter adapter = new MyRecyclerViewAdapter(this, listaEquipos, codigoLliga);
        recyclerView.setAdapter(adapter);

        if (hiHaConnexio()) {
            cargarDatosDeInternet();
        } else {
            Toast.makeText(this, "No hay conexión a Internet", Toast.LENGTH_LONG).show();
        }
    }

    private void cargarDatosDeInternet() {
        // Forzamos minúsculas para el nombre del archivo .json de la liga
        String url = baseUrl + codigoLliga.toLowerCase().trim() + ".json";
        Log.d("DEBUG_JSON", "Cargando lista desde URL: " + url);

        RequestQueue queue = Volley.newRequestQueue(this);

        JsonObjectRequest request = new JsonObjectRequest(url, null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            listaEquipos.clear();

                            if (response.has("teams")) {
                                JSONArray jsonArray = response.getJSONArray("teams");

                                for (int i = 0; i < jsonArray.length(); i++) {
                                    JSONObject obj = jsonArray.getJSONObject(i);

                                    // Usamos las claves que me pasaste del JSON de la NBA
                                    String nombre = obj.getString("team_name");
                                    // Este código es el que se enviará al Detalle (ej: "LAL")
                                    String codigo = obj.getString("team_abbreviation");

                                    // Construimos la imagen localmente si el JSON no la trae
                                    String imagen = codigo.toLowerCase() + ".png";

                                    Equip equipo = new Equip(nombre, codigo, imagen);
                                    listaEquipos.add(equipo);
                                }
                                recyclerView.getAdapter().notifyDataSetChanged();
                            } else {
                                Log.e("DEBUG_JSON", "No se encontró la clave 'teams' en el JSON");
                            }

                        } catch (JSONException e) {
                            Log.e("DEBUG_JSON", "Error parsing: " + e.getMessage());
                            Toast.makeText(LlistaEquipsActivity.this, "Error en el formato del servidor", Toast.LENGTH_SHORT).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(LlistaEquipsActivity.this, "Error de Red: Archivo no encontrado", Toast.LENGTH_SHORT).show();
                    }
                });

        queue.add(request);
    }

    private boolean hiHaConnexio() {
        ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
        return activeNetwork != null && activeNetwork.isConnectedOrConnecting();
    }
}