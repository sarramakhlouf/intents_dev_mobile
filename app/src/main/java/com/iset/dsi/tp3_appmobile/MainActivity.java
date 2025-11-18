package com.iset.dsi.tp3_appmobile;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText txtname, txtage, txttel, txtweb;

    Button btnOk;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        txtname = findViewById(R.id.v_name);
        txtage = findViewById(R.id.v_age);
        txttel = findViewById(R.id.v_tel);
        txtweb = findViewById(R.id.s_web);
        btnOk = findViewById(R.id.btnOk);

        btnOk.setOnClickListener(view -> {
            String nom = txtname.getText().toString().trim();
            String age = txtage.getText().toString().trim();
            String tel = txttel.getText().toString().trim();
            String site = txtweb.getText().toString().trim();

            boolean isValid = true;

            if (nom.isEmpty()){
                txtname.setBackgroundColor(Color.parseColor("#BC2424"));
                isValid = false;
            }
            else {
                txtname.setBackgroundColor(Color.parseColor("#50B855"));
            }

            if (age.isEmpty()){
                txtage.setBackgroundColor(Color.parseColor("#FFCCCC"));
                isValid = false;
            }
            else {
                txtage.setBackgroundColor(Color.parseColor("#50B855"));
            }

            if (tel.isEmpty()){
                txttel.setBackgroundColor(Color.parseColor("#FFCCCC"));
                isValid = false;
            }
            else{
                txttel.setBackgroundColor(Color.parseColor("#50B855"));
            }

            if (site.isEmpty()){
                txtweb.setBackgroundColor(Color.parseColor("#FFCCCC"));
                isValid = false;
            }
            else {
                txtweb.setBackgroundColor(Color.parseColor("#50B855"));
            }

            /*if (isValid) {
                Toast.makeText(this,
                        "Toutes les données sont valides \n" +
                                "Nom : " + nom + "\n" +
                                "Âge : " + age + "\n" +
                                "Site : " + site + "\n" +
                                "Téléphone : " + tel,
                        Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "Veuillez corriger les champs invalides ", Toast.LENGTH_SHORT).show();
            }*/
            if (isValid) {
                Intent intent = new Intent(MainActivity.this, secondActivity.class);
                intent.putExtra("nom", nom);
                intent.putExtra("age", age);
                intent.putExtra("tel", tel);
                intent.putExtra("site", site);
                startActivity(intent);
            } else {
                Toast.makeText(this, "Veuillez corriger les champs en rouge.", Toast.LENGTH_SHORT).show();
            }


        });

    }
}