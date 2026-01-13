package com.example.pt6;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.ImageRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

public class DetallEquipActivity extends AppCompatActivity {

    private TextView tvTitulos, tvEstadio;
    private ImageView ivEscudo;
    private String liga;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detall_equip);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvTitulos = findViewById(R.id.tvTitulos);
        tvEstadio = findViewById(R.id.tvEstadio);
        ivEscudo = findViewById(R.id.ivEscudoDetalle);

        // Recuperar datos enviados por el adaptador
        liga = getIntent().getStringExtra("CODI_LLIGA");
        String equipo = getIntent().getStringExtra("CODI_EQUIP");

        if (liga != null && equipo != null) {
            // Construimos la URL: https://www.vidalibarraquer.net/android/sports/mlb/ari.json
            String url = "https://www.vidalibarraquer.net/android/sports/"
                    + liga.toLowerCase().trim() + "/"
                    + equipo.toLowerCase().trim() + ".json";

            Log.d("DEBUG_DETALLE", "Pidiendo JSON a: " + url);
            cargarDetalles(url);
        }
    }

    private void cargarDetalles(String url) {
        RequestQueue queue = Volley.newRequestQueue(this);

        JsonObjectRequest request = new JsonObjectRequest(url, null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            // El formato proporcionado indica que los datos vienen en un array llamado "data"
                            if (response.has("data")) {
                                JSONArray dataArray = response.getJSONArray("data");
                                if (dataArray.length() > 0) {
                                    JSONObject info = dataArray.getJSONObject(0);

                                    // Extraemos títulos y estadio usando las claves específicas
                                    String titulos = info.optString("titles", "Desconocido");
                                    // Usamos team_stadium según tu ejemplo
                                    String estadio = info.optString("team_stadium",
                                            info.optString("stadium", "Desconocido"));

                                    tvTitulos.setText("Títols: " + titulos);
                                    tvEstadio.setText("Estadi: " + estadio);
                                }
                            } else {
                                // Fallback por si en alguna liga los datos están en la raíz
                                String titulos = response.optString("titles", "Desconocido");
                                String estadio = response.optString("team_stadium",
                                        response.optString("stadium", "Desconocido"));

                                tvTitulos.setText("Títols: " + titulos);
                                tvEstadio.setText("Estadi: " + estadio);
                            }

                            // Gestión de la imagen
                            String equipoCod = getIntent().getStringExtra("CODI_EQUIP").toLowerCase().trim();
                            String urlFinalImagen = "https://www.vidalibarraquer.net/android/sports/"
                                    + liga.toLowerCase().trim() + "/" + equipoCod + ".png";

                            Log.d("DEBUG_DETALLE", "Pidiendo IMAGEN a: " + urlFinalImagen);
                            cargarImagen(urlFinalImagen, queue);

                        } catch (Exception e) {
                            Log.e("DEBUG_DETALLE", "Error al procesar: " + e.getMessage());
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(DetallEquipActivity.this, "No hay datos detallados para este equipo", Toast.LENGTH_SHORT).show();
                    }
                });

        queue.add(request);
    }

    private void cargarImagen(String url, RequestQueue queue) {
        ImageRequest imageRequest = new ImageRequest(url,
                new Response.Listener<Bitmap>() {
                    @Override
                    public void onResponse(Bitmap response) {
                        ivEscudo.setImageBitmap(response);
                    }
                }, 0, 0, ImageView.ScaleType.CENTER_INSIDE, null, null);

        queue.add(imageRequest);
    }
}