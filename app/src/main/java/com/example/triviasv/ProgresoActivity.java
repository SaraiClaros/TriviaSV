package com.example.triviasv;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProgresoActivity extends AppCompatActivity {

    TextView txtCorreo;
    TextView txtPuntos;
    TextView txtNivel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progreso);

        txtCorreo = findViewById(R.id.txtCorreo);
        txtPuntos = findViewById(R.id.txtPuntos);
        txtNivel = findViewById(R.id.txtNivel);

        DBHelper db = new DBHelper(this);

        String correo = Sesion.correoUsuario;

        int puntos = db.obtenerPuntos(correo);

        String nivel;

        if (puntos >= 80) {

            nivel = "🥇 Experto Cultural";

        } else if (puntos >= 50) {

            nivel = "🥈 Conocedor Cultural";

        } else {

            nivel = "🥉 Aprendiz Cultural";
        }

        txtCorreo.setText("👤 Usuario: " + correo);
        txtPuntos.setText("🏆 Puntos: " + puntos);
        txtNivel.setText(nivel);
    }
}