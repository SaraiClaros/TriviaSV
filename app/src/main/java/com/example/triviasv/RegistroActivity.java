package com.example.triviasv;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegistroActivity extends AppCompatActivity {

    EditText correo, password;
    Button guardar;
    TextView tvIrLogin;

    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        correo = findViewById(R.id.etCorreoRegistro);
        password = findViewById(R.id.etPasswordRegistro);
        guardar = findViewById(R.id.btnGuardar);
        tvIrLogin = findViewById(R.id.tvIrLogin);

        db = new DBHelper(this);

        guardar.setOnClickListener(v -> {

            String c = correo.getText().toString().trim();
            String p = password.getText().toString().trim();

            if (c.isEmpty() || p.isEmpty()) {

                Toast.makeText(
                        this,
                        "Complete todos los campos",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            if (db.existeCorreo(c)) {

                Toast.makeText(
                        this,
                        "El correo ya existe",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            boolean insertar = db.insertarUsuario(c, p);

            if (insertar) {

                Toast.makeText(
                        this,
                        "Usuario registrado",
                        Toast.LENGTH_SHORT
                ).show();

                finish();
            } else {

                Toast.makeText(
                        this,
                        "Error al registrar usuario",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        tvIrLogin.setOnClickListener(v -> {
            finish();
        });
    }
}