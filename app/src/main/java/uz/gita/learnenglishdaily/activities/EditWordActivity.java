package uz.gita.learnenglishdaily.activities;



import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


import java.util.List;

import uz.gita.learnenglishdaily.R;
import uz.gita.learnenglishdaily.models.FillQuestion;
import uz.gita.learnenglishdaily.models.Level;
import uz.gita.learnenglishdaily.utils.AnimationUtils;
import uz.gita.learnenglishdaily.utils.DataProvider;
import uz.gita.learnenglishdaily.utils.SoundManager;

public class EditWordActivity extends AppCompatActivity {

    private TextView tvInstruction, tvProgress, tvSentence, tvFeedback, tvTimer;
    private ProgressBar progressBarTimer;
    private EditText etAnswer;
    private Button btnSubmit;
    private CardView cardQuestion;
    private ImageView ivCharacter;

    private List<FillQuestion> fillQuestions;
    private int currentQuestionIndex = 0;
    private int correctAnswers = 0;
    private int level;
    private int testCorrect, testTotal, wordCorrect, wordTotal;
    private CountDownTimer countDownTimer;
    private boolean isAnswered = false;

    private static final long TIMER_DURATION = 30000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_word);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        level = getIntent().getIntExtra("LEVEL", 1);
        testCorrect = getIntent().getIntExtra("TEST_CORRECT", 0);
        testTotal = getIntent().getIntExtra("TEST_TOTAL", 0);
        wordCorrect = getIntent().getIntExtra("WORD_CORRECT", 0);
        wordTotal = getIntent().getIntExtra("WORD_TOTAL", 0);

        tvInstruction = findViewById(R.id.tvInstruction);
        tvProgress = findViewById(R.id.tvProgress);
        tvSentence = findViewById(R.id.tvSentence);
        tvFeedback = findViewById(R.id.tvFeedback);
        tvTimer = findViewById(R.id.tvTimer);
        progressBarTimer = findViewById(R.id.progressBarTimer);
        etAnswer = findViewById(R.id.etAnswer);
        btnSubmit = findViewById(R.id.btnSubmit);
        cardQuestion = findViewById(R.id.cardQuestion);
        ivCharacter = findViewById(R.id.ivCharacter);

        Level levelData = DataProvider.getLevelData(level);
        fillQuestions = levelData.getFillQuestions();

        ivCharacter.setImageResource(R.drawable.character_thinking);

        showQuestion();

        btnSubmit.setOnClickListener(v -> {
            SoundManager.getInstance(this).playClickSound();
            if (!isAnswered) {
                checkAnswer();
            }
        });

        AnimationUtils.fadeIn(cardQuestion, 500);
    }

    private void showQuestion() {
        if (currentQuestionIndex < fillQuestions.size()) {
            isAnswered = false;
            FillQuestion question = fillQuestions.get(currentQuestionIndex);
            tvProgress.setText("Fill " + (currentQuestionIndex + 1) + "/" + fillQuestions.size());
            tvSentence.setText(question.getSentence());
            etAnswer.setText("");
            tvFeedback.setText("");

            AnimationUtils.fadeIn(tvSentence, 400);
            startTimer();
        }
    }

    private void startTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }

        progressBarTimer.setMax(30);
        progressBarTimer.setProgress(30);

        countDownTimer = new CountDownTimer(TIMER_DURATION, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                int secondsRemaining = (int) (millisUntilFinished / 1000);
                tvTimer.setText(secondsRemaining + "s");
                progressBarTimer.setProgress(secondsRemaining);

                if (secondsRemaining <= 10) {
                    tvTimer.setTextColor(getResources().getColor(R.color.error_red));
                    progressBarTimer.setProgressTintList(
                            android.content.res.ColorStateList.valueOf(getResources().getColor(R.color.error_red))
                    );
                } else {
                    tvTimer.setTextColor(getResources().getColor(R.color.accent));
                    progressBarTimer.setProgressTintList(
                            android.content.res.ColorStateList.valueOf(getResources().getColor(R.color.accent))
                    );
                }
            }

            @Override
            public void onFinish() {
                tvTimer.setText("0s");
                progressBarTimer.setProgress(0);
                if (!isAnswered) {
                    timeUpAutoCheck();
                }
            }
        }.start();
    }

    private void timeUpAutoCheck() {
        isAnswered = true;

        FillQuestion question = fillQuestions.get(currentQuestionIndex);
        SoundManager.getInstance(this).playErrorSound();
        tvFeedback.setText("Time's up! Correct: " + question.getCorrectAnswer());
        tvFeedback.setTextColor(getResources().getColor(R.color.error_red));
        AnimationUtils.shake(cardQuestion);
        AnimationUtils.redGlow(cardQuestion);
        AnimationUtils.fadeIn(tvFeedback, 300);

        ivCharacter.setImageResource(R.drawable.character_sad);
        AnimationUtils.shake(ivCharacter);

        currentQuestionIndex++;

        if (currentQuestionIndex < fillQuestions.size()) {
            new android.os.Handler().postDelayed(() -> {
                ivCharacter.setImageResource(R.drawable.character_thinking);
                showQuestion();
            }, 2000);
        } else {
            new android.os.Handler().postDelayed(this::navigateToResult, 2000);
        }
    }

    private void checkAnswer() {
        if (isAnswered) return;

        String userAnswer = etAnswer.getText().toString().trim();

        if (userAnswer.isEmpty()) {
            return;
        }

        isAnswered = true;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }

        FillQuestion question = fillQuestions.get(currentQuestionIndex);

        if (question.isCorrect(userAnswer)) {
            correctAnswers++;
            SoundManager.getInstance(this).playSuccessSound();
            tvFeedback.setText("Correct!");
            tvFeedback.setTextColor(getResources().getColor(R.color.correct_green));
            AnimationUtils.greenGlow(cardQuestion);

            ivCharacter.setImageResource(R.drawable.character_happy);
            AnimationUtils.pulse(ivCharacter);
        } else {
            SoundManager.getInstance(this).playErrorSound();
            tvFeedback.setText("Wrong! Correct: " + question.getCorrectAnswer());
            tvFeedback.setTextColor(getResources().getColor(R.color.error_red));
            AnimationUtils.shake(cardQuestion);
            AnimationUtils.redGlow(cardQuestion);

            ivCharacter.setImageResource(R.drawable.character_sad);
            AnimationUtils.shake(ivCharacter);
        }

        AnimationUtils.fadeIn(tvFeedback, 300);
        currentQuestionIndex++;

        if (currentQuestionIndex < fillQuestions.size()) {
            new android.os.Handler().postDelayed(() -> {
                ivCharacter.setImageResource(R.drawable.character_thinking);
                showQuestion();
            }, 2000);
        } else {
            new android.os.Handler().postDelayed(this::navigateToResult, 2000);
        }
    }

    private void navigateToResult() {
        int totalCorrect = testCorrect + wordCorrect + correctAnswers;
        int totalQuestions = testTotal + wordTotal + fillQuestions.size();

        Intent intent = new Intent(this, ResultActivity.class);
        intent.putExtra("LEVEL", level);
        intent.putExtra("CORRECT_ANSWERS", totalCorrect);
        intent.putExtra("TOTAL_QUESTIONS", totalQuestions);
        startActivity(intent);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }
}