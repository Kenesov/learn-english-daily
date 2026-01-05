package uz.gita.learnenglishdaily.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class PrefsManager {
    private static final String PREFS_NAME = "LearnEnglishPrefs";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_CURRENT_LEVEL = "current_level";
    private static final String KEY_LAST_SCORE = "last_score";
    private static final String KEY_DAILY_STREAK = "daily_streak";
    private static final String KEY_LAST_LOGIN = "last_login";

    private SharedPreferences prefs;
    private SharedPreferences.Editor editor;

    public PrefsManager(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        editor = prefs.edit();
    }

    public void setUsername(String username) {
        editor.putString(KEY_USERNAME, username);
        editor.apply();
    }

    public String getUsername() {
        return prefs.getString(KEY_USERNAME, null);
    }

    public void setCurrentLevel(int level) {
        editor.putInt(KEY_CURRENT_LEVEL, level);
        editor.apply();
    }

    public int getCurrentLevel() {
        return prefs.getInt(KEY_CURRENT_LEVEL, 1);
    }

    public void setLastScore(int score) {
        editor.putInt(KEY_LAST_SCORE, score);
        editor.apply();
    }

    public int getLastScore() {
        return prefs.getInt(KEY_LAST_SCORE, 0);
    }

    public void setDailyStreak(int streak) {
        editor.putInt(KEY_DAILY_STREAK, streak);
        editor.apply();
    }

    public int getDailyStreak() {
        return prefs.getInt(KEY_DAILY_STREAK, 0);
    }

    public void setLastLogin(long timestamp) {
        editor.putLong(KEY_LAST_LOGIN, timestamp);
        editor.apply();
    }

    public long getLastLogin() {
        return prefs.getLong(KEY_LAST_LOGIN, 0);
    }

    public void clearAll() {
        editor.clear();
        editor.apply();
    }

    public boolean isFirstTime() {
        return getUsername() == null;
    }
}