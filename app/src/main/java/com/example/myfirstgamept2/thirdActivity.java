package com.example.myfirstgamept2;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;


public class thirdActivity extends AppCompatActivity {
    ImageView cell_0, cell_1, cell_2, cell_3, cell_4, cell_5, cell_6, cell_7, cell_8;
    Button restart;


    ImageView[][] cells = new ImageView[3][3];
    int[][] playerWhoIsPlayingOnCells = new int[3][3];
    int currentPlayer = 1;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        restart.setOnClickListener(v -> {
            resetGame();
            Toast.makeText(this, "Game Reset!", Toast.LENGTH_SHORT).show();

        });

        cells[0][0] = findViewById(R.id.cell_0);
        cells[0][1] = findViewById(R.id.cell_1);
        cells[0][2] = findViewById(R.id.cell_2);

        cells[1][0] = findViewById(R.id.cell_3);
        cells[1][1] = findViewById(R.id.cell_4);
        cells[1][2] = findViewById(R.id.cell_5);

        cells[2][0] = findViewById(R.id.cell_6);
        cells[2][1] = findViewById(R.id.cell_7);
        cells[2][2] = findViewById(R.id.cell_8);

        restart = findViewById(R.id.restart);


        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 3; column++) {
                 int markedRow = row;
                 int markedColumn = column;
                 cells[row][column].setOnClickListener(v -> makeMove(markedRow, markedColumn));
            }
        }
    }

    @SuppressLint("SetTextI18n")
    void makeMove(int row, int col) {
        if (playerWhoIsPlayingOnCells[row][col] != 0) {
            return;
        }

        if (currentPlayer == 1) {
            cells[row][col].setImageResource(R.drawable.crossred);
            playerWhoIsPlayingOnCells[row][col] = 1;

            if (checkWin(1)) {
                Toast.makeText(this, "Player 1 Wins!", Toast.LENGTH_LONG).show();
                return;
            }
            currentPlayer = 2;

        } else {
            cells[row][col].setImageResource(R.drawable.rec);
            playerWhoIsPlayingOnCells[row][col] = 2;

            if (checkWin(2)) {
                Toast.makeText(this, "Player 2 Wins!", Toast.LENGTH_LONG).show();
                return;
            }
            currentPlayer = 1;
        }
    }


    boolean checkWin(int player) {

        for (int index = 0; index < 3; index++) {
            if (playerWhoIsPlayingOnCells[index][0] == player && playerWhoIsPlayingOnCells[index][1] == player && playerWhoIsPlayingOnCells[index][2] == player)
                return true;

            if (playerWhoIsPlayingOnCells[0][index] == player && playerWhoIsPlayingOnCells[1][index] == player && playerWhoIsPlayingOnCells[2][index] == player)
                return true;
        }

        if (playerWhoIsPlayingOnCells[0][0] == player && playerWhoIsPlayingOnCells[1][1] == player && playerWhoIsPlayingOnCells[2][2] == player)
            return true;
        if (playerWhoIsPlayingOnCells[0][2] == player && playerWhoIsPlayingOnCells[1][1] == player && playerWhoIsPlayingOnCells[2][0] == player)
            return true;

        return false;
    }


    void resetGame() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                playerWhoIsPlayingOnCells[r][c] = 0;
                cells[r][c].setImageResource(R.drawable.empty);
            }

            currentPlayer = 1;
        }
    }
}





