package com.iset.dsi.tp3_appmobile;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class thirdActivity extends AppCompatActivity {

    TextView txtTel, txtSite;
    ImageView imgPhone, imgWeb;

    String telNumber, siteUrl;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        txtTel = findViewById(R.id.txtTel);
        txtSite = findViewById(R.id.txtSite);
        imgPhone = findViewById(R.id.imgPhone);
        imgWeb = findViewById(R.id.imgWeb);

        Intent intent = getIntent();
        telNumber = intent.getStringExtra("tel");
        siteUrl = intent.getStringExtra("site");

        txtTel.setText("Téléphone : " + telNumber);
        txtSite.setText("Site Web : " + siteUrl);

        imgPhone.setOnClickListener(v -> {
            if (telNumber != null && !telNumber.isEmpty()) {
                Intent callIntent = new Intent(Intent.ACTION_DIAL);
                callIntent.setData(Uri.parse("tel:" + telNumber));
                startActivity(callIntent);
            } else {
                Toast.makeText(this, "Numéro de téléphone invalide", Toast.LENGTH_SHORT).show();
            }
        });


        imgWeb.setOnClickListener(v -> {
            if (siteUrl != null && !siteUrl.isEmpty()) {
                if (!siteUrl.startsWith("http://") && !siteUrl.startsWith("https://")) {
                    siteUrl = "https://" + siteUrl;
                }
                Intent webIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(siteUrl));
                startActivity(webIntent);
            } else {
                Toast.makeText(this, "Adresse du site invalide", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
