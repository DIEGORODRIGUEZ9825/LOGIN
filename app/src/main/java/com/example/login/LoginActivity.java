package com.example.login;
import android.content.Intent;
import android.widget.Toast;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.sql.Connection;

public class LoginActivity extends AppCompatActivity {

    EditText usuario, clave;
    TextView lblregistarse;

    Button btnregistarse;
    Button adios; // BOTON SALIR

    Connection con;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.login);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        usuario = (EditText) findViewById(R.id.txtusuario);
        clave = (EditText) findViewById(R.id.txtclave);
        lblregistarse = (TextView) findViewById(R.id.lblregistrarse);
        btnregistarse = (Button) findViewById(R.id.btningresar);
        btnregistarse.setOnClickListener(v -> {

            String user = usuario.getText().toString();
            String pass = clave.getText().toString();

            if(user.equals("admin") && pass.equals("1234")){

                Toast.makeText(LoginActivity.this,
                        "Inicio de sesión correcto",
                        Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(LoginActivity.this, MenuActivity.class);
                startActivity(intent);

            } else {

                Toast.makeText(LoginActivity.this,
                        "Usuario o contraseña incorrectos",
                        Toast.LENGTH_SHORT).show();
            }

        });

        adios = (Button) findViewById(R.id.adios); // conectar boton

        // Acción del botón salir
        adios.setOnClickListener(v -> {
            finish(); // cierra la actividad
        });

    }
}