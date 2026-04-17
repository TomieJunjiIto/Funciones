//Hernández Ramírez Samantha Agali

package com.example.funciones;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.graphics.Color;
import android.graphics.Typeface;

public class Combo extends Activity {

    Spinner comboNC;
    EditText et1;

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.vista);

        comboNC = findViewById(R.id.comboopciones);
        et1 = findViewById(R.id.textocambio);

        et1.setHintTextColor(Color.parseColor("#555555"));

        String colores[] = {"Rojo", "Verde", "Azul"};

        ArrayAdapter<String> ad = new ArrayAdapter<String>(
                this,
                android.R.layout.simple_spinner_item,
                colores
        ) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                View view = super.getView(position, convertView, parent);
                TextView textView = (TextView) view.findViewById(android.R.id.text1);

                switch(position) {
                    case 0: // Rojo
                        textView.setTextColor(Color.parseColor("#D32F2F")); // Rojo fuerte
                        break;
                    case 1: // Verde
                        textView.setTextColor(Color.parseColor("#388E3C")); // Verde fuerte
                        break;
                    case 2: // Azul
                        textView.setTextColor(Color.parseColor("#1976D2")); // Azul fuerte
                        break;
                }
                textView.setTextSize(16);
                textView.setTypeface(null, Typeface.BOLD);
                return view;
            }

            @Override
            public View getDropDownView(int position, View convertView, ViewGroup parent) {
                View view = super.getDropDownView(position, convertView, parent);
                TextView textView = (TextView) view.findViewById(android.R.id.text1);

                switch(position) {
                    case 0: // Rojo
                        textView.setTextColor(Color.parseColor("#D32F2F")); // Rojo fuerte
                        break;
                    case 1: // Verde
                        textView.setTextColor(Color.parseColor("#388E3C")); // Verde fuerte
                        break;
                    case 2: // Azul
                        textView.setTextColor(Color.parseColor("#1976D2")); // Azul fuerte
                        break;
                }
                textView.setTextSize(16);
                textView.setTypeface(null, Typeface.BOLD);
                return view;
            }
        };

        ad.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        comboNC.setAdapter(ad);

        comboNC.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                cambiarColorTextoUsuario(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }

    public void cambiarColorTextoUsuario(int posicion) {
        switch(posicion) {
            case 0: // Rojo
                et1.setTextColor(Color.parseColor("#D32F2F")); // Rojo fuerte
                break;
            case 1: // Verde
                et1.setTextColor(Color.parseColor("#388E3C")); // Verde fuerte
                break;
            case 2: // Azul
                et1.setTextColor(Color.parseColor("#1976D2")); // Azul fuerte
                break;
        }
    }
}