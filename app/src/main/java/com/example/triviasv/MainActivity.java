package com.example.triviasv;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText correo, password;
    Button btnLogin, btnRegistro;

    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        correo = findViewById(R.id.etCorreo);
        password = findViewById(R.id.etPassword);

        btnLogin = findViewById(R.id.btnLogin);
        btnRegistro = findViewById(R.id.btnRegistro);

        db = new DBHelper(this);

        // Ir a Registro
        btnRegistro.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    RegistroActivity.class
            );

            startActivity(intent);

        });

        // Iniciar Sesión
        btnLogin.setOnClickListener(v -> {

            String c = correo.getText().toString().trim();
            String p = password.getText().toString().trim();

            if (c.isEmpty() || p.isEmpty()) {

                Toast.makeText(
                        MainActivity.this,
                        "Complete todos los campos",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            boolean login = db.verificarUsuario(c, p);

            if (login) {

                // Guardar usuario actual
                Sesion.correoUsuario = c;

                Toast.makeText(
                        MainActivity.this,
                        "Bienvenido",
                        Toast.LENGTH_SHORT
                ).show();

                Intent intent = new Intent(
                        MainActivity.this,
                        InicioActivity.class
                );

                startActivity(intent);

                finish();

            } else {

                Toast.makeText(
                        MainActivity.this,
                        "Correo o contraseña incorrectos",
                        Toast.LENGTH_SHORT
                ).show();

            }

        });
    }
}


