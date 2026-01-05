
package uz.gita.learnenglishdaily.activities;



import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import uz.gita.learnenglishdaily.R;
import uz.gita.learnenglishdaily.utils.AnimationUtils;
import uz.gita.learnenglishdaily.utils.PrefsManager;
import uz.gita.learnenglishdaily.utils.SoundManager;


public class ResultActivity extends AppCompatActivity {

    private TextView tvTitle, tvUsername, tvScore, tvCorrectAnswers, tvMessage;
    private Button btnNextLevel, btnHome, btnRestart;
    private ImageView ivCharacter;
    private PrefsManager prefsManager;

    private int level;
    private int correctAnswers;
    private int totalQuestions;
    private int scorePercentage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        prefsManager = new PrefsManager(this);

        level = getIntent().getIntExtra("LEVEL", 1);
        correctAnswers = getIntent().getIntExtra("CORRECT_ANSWERS", 0);
        totalQuestions = getIntent().getIntExtra("TOTAL_QUESTIONS", 1);

        scorePercentage = (correctAnswers * 100) / totalQuestions;

        tvTitle = findViewById(R.id.tvTitle);
        tvUsername = findViewById(R.id.tvUsername);
        tvScore = findViewById(R.id.tvScore);
        tvCorrectAnswers = findViewById(R.id.tvCorrectAnswers);
        tvMessage = findViewById(R.id.tvMessage);
        btnNextLevel = findViewById(R.id.btnNextLevel);
        btnHome = findViewById(R.id.btnHome);
        btnRestart = findViewById(R.id.btnRestart);
        ivCharacter = findViewById(R.id.ivCharacter);

        displayResults();
        setupButtons();
        playAnimations();
    }

    private void displayResults() {
        String username = prefsManager.getUsername();
        tvUsername.setText("Well Done, " + username + "!");
        tvScore.setText(scorePercentage + "%");
        tvCorrectAnswers.setText("Correct: " + correctAnswers + "/" + totalQuestions);

        if (scorePercentage >= 60) {
            tvTitle.setText(" Congratulations! ");
            tvMessage.setText("You passed Level " + level + "!");
            ivCharacter.setImageResource(R.drawable.character_celebrate);
            SoundManager.getInstance(this).playSuccessSound();

            int currentLevel = prefsManager.getCurrentLevel();
            if (level >= currentLevel) {
                prefsManager.setCurrentLevel(level + 1);
                SoundManager.getInstance(this).playUnlockSound();
            }

            prefsManager.setLastScore(scorePercentage);
            btnNextLevel.setVisibility(View.VISIBLE);
            btnRestart.setVisibility(View.GONE);
        } else {
            tvTitle.setText("Try Again");
            tvMessage.setText("You need 60% to pass. Keep practicing!");
            ivCharacter.setImageResource(R.drawable.character_sad);
            SoundManager.getInstance(this).playErrorSound();
            btnNextLevel.setVisibility(View.GONE);
            btnRestart.setVisibility(View.VISIBLE);
        }
    }

    private void setupButtons() {
        btnNextLevel.setOnClickListener(v -> {
            SoundManager.getInstance(this).playClickSound();
            navigateToHome();
        });

        btnHome.setOnClickListener(v -> {
            SoundManager.getInstance(this).playClickSound();
            navigateToHome();
        });

        btnRestart.setOnClickListener(v -> {
            SoundManager.getInstance(this).playClickSound();
            Intent intent = new Intent(this, TestActivity.class);
            intent.putExtra("LEVEL", level);
            startActivity(intent);
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            finish();
        });
    }

    private void playAnimations() {
        AnimationUtils.fadeIn(tvTitle, 500);

        new android.os.Handler().postDelayed(() -> {
            AnimationUtils.fadeIn(tvUsername, 500);
        }, 300);

        new android.os.Handler().postDelayed(() -> {
            AnimationUtils.scaleUp(tvScore);
        }, 600);

        new android.os.Handler().postDelayed(() -> {
            AnimationUtils.fadeIn(tvCorrectAnswers, 500);
        }, 900);

        new android.os.Handler().postDelayed(() -> {
            AnimationUtils.fadeIn(tvMessage, 500);
        }, 1200);

        new android.os.Handler().postDelayed(() -> {
            AnimationUtils.scaleUp(ivCharacter);
        }, 1500);

        new android.os.Handler().postDelayed(() -> {
            AnimationUtils.slideInFromBottom(btnNextLevel.getVisibility() == View.VISIBLE ? btnNextLevel : btnRestart, 500);
            AnimationUtils.slideInFromBottom(btnHome, 500);
        }, 1800);
    }

    private void navigateToHome() {
        Intent intent = new Intent(this, HomeActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        finish();
    }
}