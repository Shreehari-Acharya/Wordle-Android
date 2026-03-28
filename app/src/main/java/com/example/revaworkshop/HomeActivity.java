package com.example.revaworkshop;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Arrays;
import java.util.Collections;
import java.util.Random;
import java.util.concurrent.TimeUnit;

import nl.dionsegijn.konfetti.core.Party;
import nl.dionsegijn.konfetti.core.Position;
import nl.dionsegijn.konfetti.core.emitter.Emitter;
import nl.dionsegijn.konfetti.core.models.Shape;
import nl.dionsegijn.konfetti.core.models.Size;
import nl.dionsegijn.konfetti.xml.KonfettiView;
import nl.dionsegijn.konfetti.core.Rotation;

public class HomeActivity extends AppCompatActivity {

    String[] words = {
            "APPLE", "GRAPE", "MANGO", "CHAIR", "PLANT",
            "BRICK", "TRAIN", "SMILE", "LIGHT", "WATER",
            "HOUSE", "BRAIN", "SWEET", "CRANE", "STONE",
            "SHINE", "PLANE", "SOUND", "FLAME", "BRAVE",
            "CLOUD", "DRINK", "BLEND", "TRUST", "FRAME",
            "SCALE", "PRIDE", "GLASS", "MUSIC", "EARTH"
    };

    String targetWord;

    int currentRow = 0;
    boolean gameOver = false;

    TextView[][] grid = new TextView[6][5];

    EditText inputWord;
    Button btnSubmit, btnReset;

    KonfettiView konfettiView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        targetWord = words[new Random().nextInt(words.length)];

        initGrid();

        inputWord = findViewById(R.id.inputWord);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnReset = findViewById(R.id.btnReset);
        konfettiView = findViewById(R.id.konfettiView);

        btnSubmit.setOnClickListener(v -> {

            if (gameOver) return;

            String guess = inputWord.getText().toString().toUpperCase();

            if (guess.length() != 5) {
                showMessage("Enter 5-letter word");
                return;
            }

            if (currentRow >= 6) return;

            fillRow(guess);
            checkGuess(guess);

            if (guess.equals(targetWord)) {
                gameOver = true;
                showMessage("🎉 You Win!");
                showConfetti();
            } else if (currentRow == 6) {
                gameOver = true;
                showMessage("❌ You Lost! Word: " + targetWord);
            }

            inputWord.setText("");
        });

        btnReset.setOnClickListener(v -> resetGame());
    }

    void initGrid() {
        for (int r = 0; r < 6; r++) {
            for (int c = 0; c < 5; c++) {
                String id = "r" + r + "c" + c;
                int resId = getResources().getIdentifier(id, "id", getPackageName());
                grid[r][c] = findViewById(resId);
            }
        }
    }

    void fillRow(String guess) {
        for (int i = 0; i < 5; i++) {
            grid[currentRow][i].setText(String.valueOf(guess.charAt(i)));
        }
    }

    void checkGuess(String guess) {

        boolean[] used = new boolean[5];

        for (int i = 0; i < 5; i++) {
            if (guess.charAt(i) == targetWord.charAt(i)) {
                grid[currentRow][i].setBackgroundResource(R.drawable.box_correct);
                used[i] = true;
            }
        }

        for (int i = 0; i < 5; i++) {

            if (guess.charAt(i) == targetWord.charAt(i)) continue;

            boolean found = false;

            for (int j = 0; j < 5; j++) {
                if (!used[j] && guess.charAt(i) == targetWord.charAt(j)) {
                    found = true;
                    used[j] = true;
                    break;
                }
            }

            if (found) {
                grid[currentRow][i].setBackgroundResource(R.drawable.box_present);
            } else {
                grid[currentRow][i].setBackgroundResource(R.drawable.box_absent);
            }
        }

        currentRow++;
    }

    void showConfetti() {
        Party party = new Party(
                270, 360, 10f, 20f, 0.95f,
                Arrays.asList(new Size(8, 3f, 1f), new Size(14, 6f, 2f)),
                Arrays.asList(Color.GREEN, Color.YELLOW, Color.MAGENTA, Color.CYAN, Color.RED, 0xFFFF8C00),
                Arrays.asList(Shape.Square.INSTANCE, Shape.Circle.INSTANCE),
                3000L, true,
                new Position.Relative(0.5, 0.0),
                0, Rotation.Companion.enabled(),
                new Emitter(3000L, TimeUnit.MILLISECONDS).perSecond(100)
        );

        konfettiView.start(party);
    }

    void showMessage(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_LONG).show();
    }

    void resetGame() {

        currentRow = 0;
        gameOver = false;

        targetWord = words[new Random().nextInt(words.length)];

        for (int r = 0; r < 6; r++) {
            for (int c = 0; c < 5; c++) {
                grid[r][c].setText("");
                grid[r][c].setBackgroundResource(R.drawable.box_bg);
            }
        }

        inputWord.setText("");
        inputWord.requestFocus();
    }
}