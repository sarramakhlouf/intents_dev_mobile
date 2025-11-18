package com.iset.dsi.tp3_appmobile;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity3td2 extends AppCompatActivity {
    RadioButton btnRouge, btnVert, btnBleu, btnJaune;
    Button btnChoisir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_activity3td2);

        btnRouge = findViewById(R.id.rRouge);
        btnVert  = findViewById(R.id.rVert);
        btnBleu = findViewById(R.id.rBleu);
        btnJaune = findViewById(R.id.rJaune);
        btnChoisir = findViewById(R.id.btnChoisir);
    }

    public void choisir (View v){
        Intent resultInt = new Intent();
        int couleur = 0;

        if (btnRouge.isChecked())
            couleur = getResources().getColor(R.color.rouge);
        else if (btnVert.isChecked())
            couleur = getResources().getColor(R.color.vert);
        else if (btnBleu.isChecked())
            couleur = getResources().getColor(R.color.bleu);
        else if (btnJaune.isChecked())
            couleur = getResources().getColor(R.color.jaune);

        resultInt.putExtra("couleur", couleur);
        setResult(RESULT_OK, resultInt);
        finish();
    }
}