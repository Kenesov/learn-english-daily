package uz.gita.learnenglishdaily.utils;


import android.content.Context;
import android.media.MediaPlayer;
import android.util.Log;

public class SoundManager {
    private static SoundManager instance;
    private Context context;
    private MediaPlayer mediaPlayer;
    private static final String TAG = "SoundManager";

    private SoundManager(Context context) {
        this.context = context.getApplicationContext();
    }

    public static synchronized SoundManager getInstance(Context context) {
        if (instance == null) {
            instance = new SoundManager(context);
        }
        return instance;
    }

    public void playSound(String soundName) {
        try {
            int resId = context.getResources().getIdentifier(soundName, "raw", context.getPackageName());
            if (resId != 0) {
                if (mediaPlayer != null) {
                    mediaPlayer.release();
                }
                mediaPlayer = MediaPlayer.create(context, resId);
                mediaPlayer.setOnCompletionListener(mp -> {
                    mp.release();
                    mediaPlayer = null;
                });
                mediaPlayer.start();
            }
        } catch (Exception e) {
            Log.e(TAG, "Error playing sound: " + soundName, e);
        }
    }

    public void playClickSound() {
        playSound("click");
    }

    public void playSuccessSound() {
        playSound("success");
    }

    public void playErrorSound() {
        playSound("error");
    }

    public void playChipSound() {
        playSound("chip");
    }

    public void playUnlockSound() {
        playSound("unlock");
    }

    public void release() {
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}