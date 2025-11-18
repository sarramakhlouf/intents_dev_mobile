package com.iset.dsi.tp3_appmobile;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2td2 extends AppCompatActivity {

    RelativeLayout layout;
    EditText taille;
    RadioButton gras, italic;
    TextView texte;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_activity2td2);

        layout = findViewById(R.id.layout);
        taille = findViewById(R.id.taille);
        gras = findViewById(R.id.gras);
        italic = findViewById(R.id.italique);
        texte = findViewById(R.id.texte);
    }

    public void modifier(View view) {
        String tailleStr = taille.getText().toString();

        if (!tailleStr.isEmpty()) {
            float tailleTexte = Float.parseFloat(tailleStr);
            texte.setTextSize(tailleTexte);
        }

        if (gras.isChecked()) {
            texte.setTypeface(Typeface.defaultFromStyle(Typeface.BOLD));
        } else if (italic.isChecked()) {
            texte.setTypeface(Typeface.defaultFromStyle(Typeface.ITALIC));
        } else {
            texte.setTypeface(Typeface.defaultFromStyle(Typeface.NORMAL));
        }
    }

    public void modifierColor(View v) {
        Intent i = new Intent(this, MainActivity3td2.class);
        startActivityForResult(i, 25);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 25 && resultCode == RESULT_OK && data != null) {
            int clr = data.getIntExtra("couleur", 0);
            layout.setBackgroundColor(clr);
        }
    }
}