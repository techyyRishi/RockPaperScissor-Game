package com.example.playrps;

import androidx.appcompat.app.AppCompatActivity;


import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;


import java.util.Random;

public class MainActivity extends AppCompatActivity {

    ImageView imgPlayer, imgComputer;
    TextView tvResult, tvUserScore, tvCompScore, tvSeriesInfo;
    Button btnRock, btnPaper, btnScissor, btnReset;

    int userScore = 0, compScore = 0, rounds = 0;
    final int MAX_ROUNDS = 10;

    MediaPlayer winSound, loseSound, drawSound;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imgPlayer = findViewById(R.id.imgPlayer);
        imgComputer = findViewById(R.id.imgComputer);
        tvResult = findViewById(R.id.tvResult);

        tvUserScore = findViewById(R.id.tvUserScore);
        tvCompScore = findViewById(R.id.tvCompScore);
        tvSeriesInfo = findViewById(R.id.tvSeriesInfo);

        btnRock = findViewById(R.id.btnRock);
        btnPaper = findViewById(R.id.btnPaper);
        btnScissor = findViewById(R.id.btnScissor);
        btnReset = findViewById(R.id.btnReset);

        winSound = MediaPlayer.create(this, R.raw.win_mp3);
        loseSound = MediaPlayer.create(this, R.raw.loose_mp3);
        drawSound = MediaPlayer.create(this, R.raw.draw_mp3);

        btnRock.setOnClickListener(v -> playRound(0));
        btnPaper.setOnClickListener(v -> playRound(1));
        btnScissor.setOnClickListener(v -> playRound(2));
        btnReset.setOnClickListener(v -> resetGame());
    }

    void playRound(int playerChoice) {
        if (rounds >= MAX_ROUNDS) return;

        Random random = new Random();
        int computerChoice = random.nextInt(3);

        int[] imgs = {R.drawable.rock_n, R.drawable.paper_n, R.drawable.scissor_n};
        imgPlayer.setImageResource(imgs[playerChoice]);
        imgComputer.setImageResource(imgs[computerChoice]);

        animateViews();

        if (playerChoice == computerChoice) {
            tvResult.setText("Draw!");
            tvResult.setTextColor(0xFFFFFF00);
            drawSound.start();
        } else if ((playerChoice == 0 && computerChoice == 2) ||
                (playerChoice == 1 && computerChoice == 0) ||
                (playerChoice == 2 && computerChoice == 1)) {
            tvResult.setText("You Win!");
            tvResult.setTextColor(0xFF00FF00);
            userScore++;
            winSound.start();
        } else {
            tvResult.setText("You Lose!");
            tvResult.setTextColor(0xFFFF0000);
            compScore++;
            loseSound.start();
        }

        tvUserScore.setText("Your Score: " + userScore);
        tvCompScore.setText("Computer Score: " + compScore);
        tvSeriesInfo.setText("Match: " + (rounds + 1) + " / " + MAX_ROUNDS);

        rounds++;

        if (rounds == MAX_ROUNDS) endSeries();
    }

    void endSeries() {
        if (userScore > compScore) {
            tvResult.setText("🎉 SERIES WINNER: YOU! 🎉");
            tvResult.setTextColor(0xFF00FF00);
        } else if (userScore < compScore) {
            tvResult.setText("💀 SERIES LOST! 💀");
            tvResult.setTextColor(0xFFFF0000);
        } else {
            tvResult.setText("🤝 SERIES DRAW 🤝");
            tvResult.setTextColor(0xFFFFFF00);
        }

        disableButtons(true);
    }

    void resetGame() {
        userScore = 0;
        compScore = 0;
        rounds = 0;

        tvUserScore.setText("Your Score: 0");
        tvCompScore.setText("Computer Score: 0");
        tvSeriesInfo.setText("Match: 1 / 10");

        tvResult.setText("Make your move!");
        tvResult.setTextColor(0xFFFFFFFF);

        imgPlayer.setImageResource(R.drawable.rock_n);
        imgComputer.setImageResource(R.drawable.rock_n);

        disableButtons(false);
    }

    void disableButtons(boolean disable) {
        btnRock.setEnabled(!disable);
        btnPaper.setEnabled(!disable);
        btnScissor.setEnabled(!disable);
    }

    void animateViews() {
        Animation bounce = new ScaleAnimation(
                0.8f, 1.1f,
                0.8f, 1.1f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f);
        bounce.setDuration(150);
        imgPlayer.startAnimation(bounce);
        imgComputer.startAnimation(bounce);
    }
}