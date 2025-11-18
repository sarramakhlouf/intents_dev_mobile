package com.iset.dsi.tp3_appmobile;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class secondActivity extends AppCompatActivity {
    TextView txtInfo;

    Button btnOk, btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        txtInfo = findViewById(R.id.txtInfo);
        btnOk = findViewById(R.id.btnOk);
        btnBack = findViewById(R.id.btnBack);

        Intent intent = getIntent();
        String nom = intent.getStringExtra("nom");
        String age = intent.getStringExtra("age");
        String tel = intent.getStringExtra("tel");
        String site = intent.getStringExtra("site");


        txtInfo.setText("Nom : " + nom + "\n" +
                "Âge : " + age + "\n" +
                "Téléphone : " + tel + "\n" +
                "Site Web : " + site);

        btnOk.setOnClickListener(v -> {
            Intent i = new Intent(secondActivity.this, thirdActivity.class);
            i.putExtra("tel", tel);
            i.putExtra("site", site);
            startActivity(i);
        });

        btnBack.setOnClickListener(v -> finish());
    }
}
