package uz.gita.learnenglishdaily.activities;


import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import uz.gita.learnenglishdaily.R;
import uz.gita.learnenglishdaily.models.Level;
import uz.gita.learnenglishdaily.models.WordQuestion;
import uz.gita.learnenglishdaily.utils.AnimationUtils;
import uz.gita.learnenglishdaily.utils.DataProvider;
import uz.gita.learnenglishdaily.utils.SoundManager;

public class WordActivity extends AppCompatActivity {

    private TextView tvInstruction, tvProgress, tvSentence, tvTimer;
    private ProgressBar progressBarTimer;
    private ChipGroup chipGroupWords, chipGroupAnswer;
    private Button btnCheck;
    private CardView cardQuestion;
    private ImageView ivCharacter;

    private List<WordQuestion> wordQuestions;
    private int currentQuestionIndex = 0;
    private int correctAnswers = 0;
    private int level;
    private int previousCorrect, previousTotal;
    private CountDownTimer countDownTimer;
    private boolean isAnswered = false;

    private static final long TIMER_DURATION = 30000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_word);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        level = getIntent().getIntExtra("LEVEL", 1);
        previousCorrect = getIntent().getIntExtra("CORRECT_ANSWERS", 0);
        previousTotal = getIntent().getIntExtra("TOTAL_QUESTIONS", 0);

        tvInstruction = findViewById(R.id.tvInstruction);
        tvProgress = findViewById(R.id.tvProgress);
        tvSentence = findViewById(R.id.tvSentence);
        tvTimer = findViewById(R.id.tvTimer);
        progressBarTimer = findViewById(R.id.progressBarTimer);
        chipGroupWords = findViewById(R.id.chipGroupWords);
        chipGroupAnswer = findViewById(R.id.chipGroupAnswer);
        btnCheck = findViewById(R.id.btnCheck);
        cardQuestion = findViewById(R.id.cardQuestion);
        ivCharacter = findViewById(R.id.ivCharacter);

        Level levelData = DataProvider.getLevelData(level);
        wordQuestions = levelData.getWordQuestions();

        ivCharacter.setImageResource(R.drawable.character_thinking);

        showQuestion();

        btnCheck.setOnClickListener(v -> {
            SoundManager.getInstance(this).playClickSound();
            if (!isAnswered) {
                checkAnswer();
            }
        });

        AnimationUtils.fadeIn(cardQuestion, 500);
    }

    private void showQuestion() {
        if (currentQuestionIndex < wordQuestions.size()) {
            isAnswered = false;
            WordQuestion question = wordQuestions.get(currentQuestionIndex);
            tvProgress.setText("Word " + (currentQuestionIndex + 1) + "/" + wordQuestions.size());
            tvSentence.setVisibility(View.GONE);

            chipGroupWords.removeAllViews();
            chipGroupAnswer.removeAllViews();

            List<String> words = new ArrayList<>(question.getWords());
            Collections.shuffle(words);

            for (int i = 0; i < words.size(); i++) {
                final String word = words.get(i);
                Chip chip = new Chip(this);
                chip.setText(word);
                chip.setCheckable(false);
                chip.setClickable(true);

                final int delay = i * 100;
                chip.setAlpha(0f);
                chip.setTranslationY(50f);
                chip.postDelayed(() -> {
                    chip.animate()
                            .alpha(1f)
                            .translationY(0f)
                            .setDuration(300)
                            .start();
                }, delay);

                chip.setOnClickListener(v -> {
                    SoundManager.getInstance(this).playChipSound();
                    AnimationUtils.bounce(chip);
                    moveChipToAnswer(word);
                });

                chipGroupWords.addView(chip);
            }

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

        WordQuestion question = wordQuestions.get(currentQuestionIndex);
        tvSentence.setText("Correct: " + question.getCorrectSentence());
        tvSentence.setTextColor(getResources().getColor(R.color.error_red));
        tvSentence.setVisibility(View.VISIBLE);
        AnimationUtils.shake(cardQuestion);
        AnimationUtils.redGlow(cardQuestion);

        ivCharacter.setImageResource(R.drawable.character_sad);
        AnimationUtils.shake(ivCharacter);

        currentQuestionIndex++;

        if (currentQuestionIndex < wordQuestions.size()) {
            new android.os.Handler().postDelayed(() -> {
                ivCharacter.setImageResource(R.drawable.character_thinking);
                showQuestion();
            }, 2000);
        } else {
            new android.os.Handler().postDelayed(this::navigateToEditWord, 2000);
        }
    }

    private void moveChipToAnswer(String word) {
        for (int i = 0; i < chipGroupWords.getChildCount(); i++) {
            Chip chip = (Chip) chipGroupWords.getChildAt(i);
            if (chip.getText().toString().equals(word)) {
                chipGroupWords.removeView(chip);

                Chip answerChip = new Chip(this);
                answerChip.setText(word);
                answerChip.setCheckable(false);
                answerChip.setClickable(true);
                answerChip.setOnClickListener(v -> {
                    SoundManager.getInstance(this).playChipSound();
                    moveChipBack(word);
                });

                chipGroupAnswer.addView(answerChip);
                AnimationUtils.scaleUp(answerChip);
                break;
            }
        }
    }

    private void moveChipBack(String word) {
        for (int i = 0; i < chipGroupAnswer.getChildCount(); i++) {
            Chip chip = (Chip) chipGroupAnswer.getChildAt(i);
            if (chip.getText().toString().equals(word)) {
                chipGroupAnswer.removeView(chip);

                Chip originalChip = new Chip(this);
                originalChip.setText(word);
                originalChip.setCheckable(false);
                originalChip.setClickable(true);
                originalChip.setOnClickListener(v -> {
                    SoundManager.getInstance(this).playChipSound();
                    AnimationUtils.bounce(originalChip);
                    moveChipToAnswer(word);
                });

                chipGroupWords.addView(originalChip);
                AnimationUtils.scaleUp(originalChip);
                break;
            }
        }
    }

    private void checkAnswer() {
        if (isAnswered) return;

        isAnswered = true;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }

        StringBuilder userAnswer = new StringBuilder();
        for (int i = 0; i < chipGroupAnswer.getChildCount(); i++) {
            Chip chip = (Chip) chipGroupAnswer.getChildAt(i);
            if (i > 0) userAnswer.append(" ");
            userAnswer.append(chip.getText().toString());
        }

        WordQuestion question = wordQuestions.get(currentQuestionIndex);

        if (question.isCorrect(userAnswer.toString())) {
            correctAnswers++;
            SoundManager.getInstance(this).playSuccessSound();
            tvSentence.setText(question.getCorrectSentence());
            tvSentence.setTextColor(getResources().getColor(R.color.correct_green));
            tvSentence.setVisibility(View.VISIBLE);
            AnimationUtils.greenGlow(cardQuestion);
            AnimationUtils.fadeIn(tvSentence, 300);

            ivCharacter.setImageResource(R.drawable.character_happy);
            AnimationUtils.pulse(ivCharacter);
        } else {
            SoundManager.getInstance(this).playErrorSound();
            tvSentence.setText("Correct: " + question.getCorrectSentence());
            tvSentence.setTextColor(getResources().getColor(R.color.error_red));
            tvSentence.setVisibility(View.VISIBLE);
            AnimationUtils.shake(cardQuestion);
            AnimationUtils.redGlow(cardQuestion);
            AnimationUtils.fadeIn(tvSentence, 300);

            ivCharacter.setImageResource(R.drawable.character_sad);
            AnimationUtils.shake(ivCharacter);
        }

        currentQuestionIndex++;

        if (currentQuestionIndex < wordQuestions.size()) {
            new android.os.Handler().postDelayed(() -> {
                ivCharacter.setImageResource(R.drawable.character_thinking);
                showQuestion();
            }, 2000);
        } else {
            new android.os.Handler().postDelayed(this::navigateToEditWord, 2000);
        }
    }

    private void navigateToEditWord() {
        Intent intent = new Intent(this, EditWordActivity.class);
        intent.putExtra("LEVEL", level);
        intent.putExtra("TEST_CORRECT", previousCorrect);
        intent.putExtra("TEST_TOTAL", previousTotal);
        intent.putExtra("WORD_CORRECT", correctAnswers);
        intent.putExtra("WORD_TOTAL", wordQuestions.size());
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