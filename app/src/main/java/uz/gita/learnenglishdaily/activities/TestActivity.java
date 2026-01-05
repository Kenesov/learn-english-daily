package uz.gita.learnenglishdaily.activities;




import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


import java.util.List;

import uz.gita.learnenglishdaily.R;
import uz.gita.learnenglishdaily.models.Level;
import uz.gita.learnenglishdaily.models.Question;
import uz.gita.learnenglishdaily.utils.AnimationUtils;
import uz.gita.learnenglishdaily.utils.DataProvider;
import uz.gita.learnenglishdaily.utils.SoundManager;

public class TestActivity extends AppCompatActivity {

    private TextView tvQuestion, tvProgress, tvTimer;
    private ProgressBar progressBarTimer;
    private RadioGroup rgOptions;
    private Button btnNext;
    private CardView cardQuestion;
    private ImageView ivCharacter;

    private List<Question> questions;
    private int currentQuestionIndex = 0;
    private int correctAnswers = 0;
    private int level;
    private CountDownTimer countDownTimer;
    private boolean isAnswered = false;

    private static final long TIMER_DURATION = 30000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_test);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        level = getIntent().getIntExtra("LEVEL", 1);

        tvQuestion = findViewById(R.id.tvQuestion);
        tvProgress = findViewById(R.id.tvProgress);
        tvTimer = findViewById(R.id.tvTimer);
        progressBarTimer = findViewById(R.id.progressBarTimer);
        rgOptions = findViewById(R.id.rgOptions);
        btnNext = findViewById(R.id.btnNext);
        cardQuestion = findViewById(R.id.cardQuestion);
        ivCharacter = findViewById(R.id.ivCharacter);

        Level levelData = DataProvider.getLevelData(level);
        questions = levelData.getQuestions();

        ivCharacter.setImageResource(R.drawable.character_thinking);
        AnimationUtils.scaleUp(ivCharacter);

        showQuestion();

        btnNext.setOnClickListener(v -> {
            SoundManager.getInstance(this).playClickSound();
            if (!isAnswered) {
                checkAnswer();
            }
        });

        AnimationUtils.fadeIn(cardQuestion, 500);
    }

    private void showQuestion() {
        if (currentQuestionIndex < questions.size()) {
            isAnswered = false;
            Question question = questions.get(currentQuestionIndex);
            tvQuestion.setText(question.getQuestion());
            tvProgress.setText("Question " + (currentQuestionIndex + 1) + "/" + questions.size());

            rgOptions.removeAllViews();
            rgOptions.clearCheck();

            for (String option : question.getOptions()) {
                RadioButton rb = new RadioButton(this);
                rb.setText(option);
                rb.setTextSize(16);
                rb.setPadding(16, 16, 16, 16);
                rgOptions.addView(rb);
            }

            AnimationUtils.fadeIn(tvQuestion, 400);

            setCharacter(R.drawable.character_thinking, () -> AnimationUtils.scaleUp(ivCharacter));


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
        SoundManager.getInstance(this).playErrorSound();
        AnimationUtils.shake(cardQuestion);
        AnimationUtils.redGlow(cardQuestion);

        setCharacter(R.drawable.character_sad, () -> AnimationUtils.shake(ivCharacter));



        currentQuestionIndex++;

        if (currentQuestionIndex < questions.size()) {
            new android.os.Handler().postDelayed(() -> {
                ivCharacter.setImageResource(R.drawable.character_thinking);
                showQuestion();
            }, 1500);
        } else {
            new android.os.Handler().postDelayed(this::navigateToWordActivity, 1500);
        }
    }

    private void checkAnswer() {
        if (isAnswered) return;

        int selectedId = rgOptions.getCheckedRadioButtonId();
        if (selectedId == -1) {
            return;
        }

        isAnswered = true;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }

        RadioButton selectedRb = findViewById(selectedId);
        String answer = selectedRb.getText().toString();
        Question question = questions.get(currentQuestionIndex);

        if (question.isCorrect(answer)) {
            correctAnswers++;
            SoundManager.getInstance(this).playSuccessSound();
            AnimationUtils.greenGlow(cardQuestion);

            setCharacter(R.drawable.character_happy, () -> AnimationUtils.pulse(ivCharacter));

        } else {
            SoundManager.getInstance(this).playErrorSound();
            AnimationUtils.shake(cardQuestion);
            AnimationUtils.redGlow(cardQuestion);

            setCharacter(R.drawable.character_sad, () -> AnimationUtils.shake(ivCharacter));

        }

        currentQuestionIndex++;

        if (currentQuestionIndex < questions.size()) {
            new android.os.Handler().postDelayed(() -> {
                setCharacter(R.drawable.character_thinking, () -> AnimationUtils.scaleUp(ivCharacter));
                showQuestion();
            }, 1500);
        } else {
            new android.os.Handler().postDelayed(this::navigateToWordActivity, 1500);
        }
    }

    private void setCharacter(int resId, Runnable anim) {
        ivCharacter.setScaleX(1f);
        ivCharacter.setScaleY(1f);
        ivCharacter.setImageResource(resId);

        if (anim != null) {
            anim.run();
        }
    }

    private void navigateToWordActivity() {
        Intent intent = new Intent(this, WordActivity.class);
        intent.putExtra("LEVEL", level);
        intent.putExtra("CORRECT_ANSWERS", correctAnswers);
        intent.putExtra("TOTAL_QUESTIONS", questions.size());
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