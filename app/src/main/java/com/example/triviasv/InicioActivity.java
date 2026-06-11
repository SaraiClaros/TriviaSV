package com.example.triviasv;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class InicioActivity extends AppCompatActivity {

    CardView d1, d2, d3, d4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.inicio_activity);

        d1 = findViewById(R.id.d1);
        d2 = findViewById(R.id.d2);
        d3 = findViewById(R.id.d3);
        d4 = findViewById(R.id.d4);

        d1.setOnClickListener(v -> {
            Intent intent = new Intent(
                    InicioActivity.this,
                    TriviaActivity.class);
            startActivity(intent);
        });

        d2.setOnClickListener(v -> {
            Intent intent = new Intent(
                    InicioActivity.this,
                    HistoriaActivity.class);
            startActivity(intent);
        });

        d3.setOnClickListener(v -> {
            Intent intent = new Intent(
                    InicioActivity.this,
                    LeyendasActivity.class);
            startActivity(intent);
        });

        d4.setOnClickListener(v -> {
            Intent intent = new Intent(
                    InicioActivity.this,
                    ProgresoActivity.class);
            startActivity(intent);
        });
    }
}
