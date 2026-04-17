//Hernández Ramírez Samantha Agali

package com.example.funciones;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnAbrirCombo = findViewById(R.id.btnAbrirCombo);
        btnAbrirCombo.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Combo.class);
            startActivity(intent);
        });
    }
}