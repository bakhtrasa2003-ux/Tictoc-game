package com.example.myfirstgamept2;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class secondActivity extends AppCompatActivity {
    Button playerSingle, twoPlayers, start;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        playerSingle = findViewById(R.id.playerSingle);
        twoPlayers = findViewById(R.id.twoPlayers);
        start = findViewById(R.id.start);

        start.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                start.setAlpha(0.5f);
                Intent intent = new Intent(secondActivity.this, thirdActivity.class);
                startActivity(intent);
            }
        });
        twoPlayers.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                twoPlayers.setAlpha(0.5f);
                Intent intent = new Intent(secondActivity.this, thirdActivity.class);
                startActivity(intent);
            }
        });
    }
}
