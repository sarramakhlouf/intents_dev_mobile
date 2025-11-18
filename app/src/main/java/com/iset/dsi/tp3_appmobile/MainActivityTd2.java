package com.iset.dsi.tp3_appmobile;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivityTd2 extends AppCompatActivity {
    EditText lien;
    Button btn1, btn2;
    ImageView imgV;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_td2);

        lien = findViewById(R.id.edittext);
        btn1 = findViewById(R.id.button1);
        btn2 = findViewById(R.id.button2);
        imgV = findViewById(R.id.imageview);


        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String urlsite = lien.getText().toString();
                Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse(urlsite));
                startActivity(i);
            }

        });
        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent galerie = new Intent(Intent.ACTION_PICK,
                        MediaStore.Images.Media.INTERNAL_CONTENT_URI);
                startActivityForResult(galerie, 37);
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 37 && resultCode == RESULT_OK && data!=null){
            Uri uri = data.getData();
            imgV.setImageURI(uri);
        }
    }
}