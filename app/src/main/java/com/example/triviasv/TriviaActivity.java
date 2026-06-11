package com.example.triviasv;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class TriviaActivity extends AppCompatActivity {

    TextView txtPregunta, txtNumeroPregunta;
    RadioButton op1, op2, op3, op4;
    RadioGroup radioGroup;
    Button btnSiguiente;
    ProgressBar progressBar;

    int preguntaActual = 0;
    int puntaje = 0;

    String[] preguntas = {
            "¿Cuál es la flor nacional de El Salvador?",
            "¿Cuál es el ave nacional de El Salvador?",
            "¿Cuál es la comida típica más representativa de El Salvador?",
            "¿Qué sitio arqueológico salvadoreño es Patrimonio de la Humanidad?",
            "¿Qué personaje pertenece a las leyendas salvadoreñas?",
            "¿Qué leyenda engaña a los hombres cerca de los ríos?",
            "¿En qué año se independizó Centroamérica de España?",
            "¿Cuál es uno de los lagos más famosos de El Salvador?",
            "¿Cuál es la moneda oficial utilizada actualmente en El Salvador?",
            "¿Cuál es el idioma oficial de El Salvador?"
    };

    String[][] opciones = {
            {"Rosa", "Orquídea", "Flor de Izote", "Girasol"},
            {"Perico", "Águila", "Colibrí", "Torogoz"},
            {"Tamales", "Yuca frita", "Atol", "Pupusas"},
            {"Tazumal", "San Andrés", "Cihuatán", "Joya de Cerén"},
            {"El Sombrerón", "La Llorona", "El Cipitío", "Nahual"},
            {"La Carreta Chillona", "La Descarnada", "La Llorona", "La Siguanaba"},
            {"1810", "1841", "1838", "1821"},
            {"Ilopango", "Güija", "Olomega", "Coatepeque"},
            {"Peso", "Quetzal", "Colón", "Dólar estadounidense"},
            {"Inglés", "Francés", "Náhuat", "Español"}
    };

    int[] respuestasCorrectas = {
            2,
            3,
            3,
            3,
            2,
            3,
            3,
            3,
            3,
            3
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trivia);

        txtPregunta = findViewById(R.id.txtPregunta);
        txtNumeroPregunta = findViewById(R.id.txtNumeroPregunta);

        op1 = findViewById(R.id.op1);
        op2 = findViewById(R.id.op2);
        op3 = findViewById(R.id.op3);
        op4 = findViewById(R.id.op4);

        radioGroup = findViewById(R.id.radioGroup);
        btnSiguiente = findViewById(R.id.btnSiguiente);
        progressBar = findViewById(R.id.progressBar);

        progressBar.setMax(preguntas.length);

        cargarPregunta();

        btnSiguiente.setOnClickListener(v -> {

            int seleccion = radioGroup.getCheckedRadioButtonId();

            if (seleccion == -1) {
                return;
            }

            int respuestaUsuario = -1;

            if (seleccion == R.id.op1) {
                respuestaUsuario = 0;
            } else if (seleccion == R.id.op2) {
                respuestaUsuario = 1;
            } else if (seleccion == R.id.op3) {
                respuestaUsuario = 2;
            } else if (seleccion == R.id.op4) {
                respuestaUsuario = 3;
            }

            verificarRespuesta(respuestaUsuario);
        });
    }

    private void cargarPregunta() {

        txtNumeroPregunta.setText(
                "Pregunta " + (preguntaActual + 1) + " de " + preguntas.length +
                        "    |    Puntaje: " + puntaje
        );

        progressBar.setProgress(preguntaActual + 1);

        txtPregunta.setText(preguntas[preguntaActual]);

        op1.setText(opciones[preguntaActual][0]);
        op2.setText(opciones[preguntaActual][1]);
        op3.setText(opciones[preguntaActual][2]);
        op4.setText(opciones[preguntaActual][3]);

        radioGroup.clearCheck();
    }

    private void verificarRespuesta(int respuestaUsuario) {

        String respuestaCorrecta =
                opciones[preguntaActual][respuestasCorrectas[preguntaActual]];

        AlertDialog.Builder builder =
                new AlertDialog.Builder(this);

        if (respuestaUsuario == respuestasCorrectas[preguntaActual]) {

            puntaje += 10;

            builder.setTitle("✅ Correcto");
            builder.setMessage("Has ganado 10 puntos.");

        } else {

            builder.setTitle("❌ Incorrecto");
            builder.setMessage(
                    "La respuesta correcta era:\n\n" +
                            respuestaCorrecta
            );
        }

        builder.setCancelable(false);

        builder.setPositiveButton("Continuar", (dialog, which) -> {

            preguntaActual++;

            if (preguntaActual < preguntas.length) {

                cargarPregunta();

            } else {

                mostrarResultado();

            }

        });

        builder.show();
    }

    private void mostrarResultado() {

        DBHelper db = new DBHelper(this);

        db.actualizarPuntos(
                Sesion.correoUsuario,
                puntaje
        );

        String nivel;

        if (puntaje >= 80) {
            nivel = "🥇 Experto Cultural";
        } else if (puntaje >= 50) {
            nivel = "🥈 Conocedor Cultural";
        } else {
            nivel = "🥉 Aprendiz Cultural";
        }

        AlertDialog.Builder builder =
                new AlertDialog.Builder(this);

        builder.setTitle("🏆 Trivia Terminada");

        builder.setMessage(
                "Puntaje Final: " + puntaje + "/100\n\n" +
                        "Nivel:\n" + nivel +
                        "\n\nTus puntos han sido guardados."
        );

        builder.setCancelable(false);

        builder.setPositiveButton(
                "Volver al Inicio",
                (dialog, which) -> finish()
        );

        builder.show();
    }
}