package com.example.login;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    Button btnsalir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        btnsalir = findViewById(R.id.btnsalir);

        btnsalir.setOnClickListener(v -> {
            finishAffinity(); // cierra toda la aplicación
        });

    }
}