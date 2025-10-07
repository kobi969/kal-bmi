package com.example.kalkulatorbmi;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    EditText poleWaga;
    EditText poleWzrost;
    Button przyciskOblicz;
    Button przyciskWyczysc;
    TextView tekstWynik;
    TextView tekstOpis;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        poleWaga = findViewById(R.id.weightInput);
        poleWzrost = findViewById(R.id.heightInput);
        przyciskOblicz = findViewById(R.id.calculateButton);
        przyciskWyczysc = findViewById(R.id.clearButton);
        tekstWynik = findViewById(R.id.resultText);
        tekstOpis = findViewById(R.id.interpretationText);


        przyciskOblicz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                obliczBMI();
            }
        });


        przyciskWyczysc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                wyczyscPola();
            }
        });
    }


    void obliczBMI() {
        String tekstWaga = poleWaga.getText().toString();
        String tekstWzrost = poleWzrost.getText().toString();


        if (tekstWaga.isEmpty() || tekstWzrost.isEmpty()) {
            pokazBlad("Błąd walidacji", "Pola nie mogą być puste!");
            return;
        }


        float waga = Float.parseFloat(tekstWaga);
        float wzrostCm = Float.parseFloat(tekstWzrost);


        if (waga <= 0 || wzrostCm <= 0) {
            pokazBlad("Błąd walidacji", "Wartości muszą być większe od zera!");
            return;
        }


        float wzrostM = wzrostCm / 100f; // <-- ważne! przeliczenie z cm na metry
        float bmi = waga / (wzrostM * wzrostM);


        tekstWynik.setText("Twoje BMI: " + String.format("%.2f", bmi));


        if (bmi < 18.5f) {
            tekstOpis.setText("Niedowaga");
            tekstOpis.setTextColor(getResources().getColor(R.color.status_underweight, null));
        } else if (bmi < 25f) {
            tekstOpis.setText("Waga prawidłowa");
            tekstOpis.setTextColor(getResources().getColor(R.color.status_good, null));
        } else if (bmi < 30f) {
            tekstOpis.setText("Nadwaga");
            tekstOpis.setTextColor(getResources().getColor(R.color.status_warning, null));
        } else {
            tekstOpis.setText("Otyłość");
            tekstOpis.setTextColor(getResources().getColor(R.color.status_bad, null));
        }
    }


    void wyczyscPola() {
        poleWaga.setText("");
        poleWzrost.setText("");
        tekstWynik.setText("");
        tekstOpis.setText("");
    }


    void pokazBlad(String tytul, String wiadomosc) {
        new AlertDialog.Builder(this)
                .setTitle(tytul)
                .setMessage(wiadomosc)
                .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                .show();
    }
}
