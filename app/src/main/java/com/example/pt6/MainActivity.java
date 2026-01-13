package com.example.pt6;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Asignamos la acción a cada imagen usando su ID del XML
        configurarBoton(R.id.imgviewmlb, "MLB");
        configurarBoton(R.id.imgviewmls, "MLS");
        configurarBoton(R.id.imgviewnba, "NBA");
        configurarBoton(R.id.imgviewnfl, "NFL");
        configurarBoton(R.id.imgviewnhl, "NHL");
    }

    // Método auxiliar para no repetir código 5 veces
    private void configurarBoton(int idImagen, String codigoLliga) {
        ImageView imagen = findViewById(idImagen);
        imagen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 1. INTENT: Preparamos el viaje a la pantalla de la lista
                Intent intent = new Intent(MainActivity.this, LlistaEquipsActivity.class);

                // 2. EXTRA: Metemos en la maleta el código (ej: "NBA") para saber qué cargar luego
                intent.putExtra("LLIGA", codigoLliga);

                // 3. START: Arrancamos el viaje
                startActivity(intent);
            }
        });
    }
}