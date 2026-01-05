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
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.CollapsingToolbarLayout;


import java.util.ArrayList;
import java.util.List;

import uz.gita.learnenglishdaily.R;
import uz.gita.learnenglishdaily.adapters.LevelAdapter;
import uz.gita.learnenglishdaily.utils.AnimationUtils;
import uz.gita.learnenglishdaily.utils.PrefsManager;
import uz.gita.learnenglishdaily.utils.SoundManager;

public class HomeActivity extends AppCompatActivity implements LevelAdapter.OnLevelClickListener {

    private TextView tvWelcome, tvProgress;
    private ImageView ivCharacter;
    private RecyclerView rvLevels;
    private Button btnRestart;
    private CollapsingToolbarLayout collapsingToolbar;
    private PrefsManager prefsManager;
    private LevelAdapter adapter;
    private static final int TOTAL_LEVELS = 10;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        prefsManager = new PrefsManager(this);

        collapsingToolbar = findViewById(R.id.collapsingToolbar);
        tvWelcome = findViewById(R.id.tvWelcome);
        tvProgress = findViewById(R.id.tvProgress);
        ivCharacter = findViewById(R.id.ivCharacter);
        rvLevels = findViewById(R.id.rvLevels);
        btnRestart = findViewById(R.id.btnRestart);

        String username = prefsManager.getUsername();
        tvWelcome.setText("Welcome, " + username + "!");
        collapsingToolbar.setTitle("Learn English Daily");

        updateProgress();

        ivCharacter.setImageResource(R.drawable.character_happy);
        AnimationUtils.pulse(ivCharacter);

        setupRecyclerView();
        checkCompletion();
    }

    private void updateProgress() {
        int currentLevel = prefsManager.getCurrentLevel();
        int completedLevels = Math.min(currentLevel - 1, TOTAL_LEVELS);
        int progressPercent = (completedLevels * 100) / TOTAL_LEVELS;
        tvProgress.setText("Progress: " + completedLevels + "/" + TOTAL_LEVELS + " (" + progressPercent + "%)");
    }

    private void setupRecyclerView() {
        List<Integer> levels = new ArrayList<>();
        for (int i = 1; i <= TOTAL_LEVELS; i++) {
            levels.add(i);
        }

        adapter = new LevelAdapter(this, levels, prefsManager.getCurrentLevel(), this);
        rvLevels.setLayoutManager(new GridLayoutManager(this, 2));
        rvLevels.setAdapter(adapter);
    }

    private void checkCompletion() {
        int currentLevel = prefsManager.getCurrentLevel();
        if (currentLevel > TOTAL_LEVELS) {
            btnRestart.setVisibility(View.VISIBLE);
            ivCharacter.setImageResource(R.drawable.character_celebrate);
            AnimationUtils.fadeIn(btnRestart, 500);
            AnimationUtils.pulse(ivCharacter);
            btnRestart.setOnClickListener(v -> {
                SoundManager.getInstance(this).playClickSound();
                prefsManager.setCurrentLevel(1);
                recreate();
            });
        } else {
            btnRestart.setVisibility(View.GONE);
        }
    }

    @Override
    public void onLevelClick(int level) {
        SoundManager.getInstance(this).playClickSound();
        AnimationUtils.fadeOut(ivCharacter, 300);

        new android.os.Handler().postDelayed(() -> {
            ivCharacter.setImageResource(R.drawable.character_thinking);
            AnimationUtils.fadeIn(ivCharacter, 300);
        }, 300);

        Intent intent = new Intent(this, TestActivity.class);
        intent.putExtra("LEVEL", level);
        startActivity(intent);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
    }

    @Override
    protected void onResume() {
        super.onResume();
        adapter.updateCurrentLevel(prefsManager.getCurrentLevel());
        updateProgress();
        checkCompletion();

        if (prefsManager.getCurrentLevel() <= TOTAL_LEVELS) {
            ivCharacter.setImageResource(R.drawable.character_happy);
        }
    }
}