package uz.gita.learnenglishdaily.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import uz.gita.learnenglishdaily.R;
import uz.gita.learnenglishdaily.utils.AnimationUtils;
import uz.gita.learnenglishdaily.utils.PrefsManager;


public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DURATION = 2500;
    private PrefsManager prefsManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        prefsManager = new PrefsManager(this);

        ImageView logoImage = findViewById(R.id.logoImage);
        ImageView characterSplash = findViewById(R.id.ivCharacterSplash);

        AnimationUtils.fadeIn(logoImage, 1000);

        new Handler().postDelayed(() -> {
            AnimationUtils.scaleUp(characterSplash);
        }, 1000);

        new Handler().postDelayed(() -> {
            if (prefsManager.isFirstTime()) {
                showUsernameDialog();
            } else {
                navigateToHome();
            }
        }, SPLASH_DURATION);
    }

    private void showUsernameDialog() {
        UsernameDialog dialog = new UsernameDialog(this, username -> {
            prefsManager.setUsername(username);
            prefsManager.setCurrentLevel(1);
            navigateToHome();
        });
        dialog.show();
    }

    private void navigateToHome() {
        Intent intent = new Intent(SplashActivity.this, HomeActivity.class);
        startActivity(intent);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        finish();
    }
}