package uz.gita.learnenglishdaily.utils;


import uz.gita.learnenglishdaily.R;

public class LevelConfig {

    public static class LevelInfo {
        public String title;
        public int iconResId;
        public int startColor;
        public int endColor;

        public LevelInfo(String title, int iconResId, int startColor, int endColor) {
            this.title = title;
            this.iconResId = iconResId;
            this.startColor = startColor;
            this.endColor = endColor;
        }
    }

    public static LevelInfo getLevelInfo(int level) {
        switch (level) {
            case 1:
                return new LevelInfo(
                        "Fruits",
                        R.drawable.fruits,
                        0xFFFF6B6B,
                        0xFFFF8E53
                );
            case 2:
                return new LevelInfo(
                        "Animals",
                        R.drawable.animals,
                        0xFF4ECDC4,
                        0xFF44A08D
                );
            case 3:
                return new LevelInfo(
                        "Home",
                        R.drawable.chair,
                        0xFF667EEA,
                        0xFF764BA2
                );
            case 4:
                return new LevelInfo(
                        "Family",
                        R.drawable.family,
                        0xFFF093FB,
                        0xFFF5576C
                );
            case 5:
                return new LevelInfo(
                        "Colors",
                        R.drawable.colors,
                        0xFFFA709A,
                        0xFFFEE140
                );
            case 6:
                return new LevelInfo(
                        "Numbers",
                        R.drawable.numbers,
                        0xFF30CFD0,
                        0xFF330867
                );
            case 7:
                return new LevelInfo(
                        "Weather",
                        R.drawable.weather,
                        0xFF4FACFE,
                        0xFF00F2FE
                );
            case 8:
                return new LevelInfo(
                        "Food",
                        R.drawable.food,
                        0xFFFF9A56,
                        0xFFFF6A88
                );
            case 9:
                return new LevelInfo(
                        "Clothes",
                        R.drawable.clothes,
                        0xFF6A11CB,
                        0xFF2575FC
                );
            case 10:
                return new LevelInfo(
                        "Conversation",
                        R.drawable.conversation,
                        0xFFFDC830,
                        0xFFF37335
                );
            default:
                return new LevelInfo(
                        "Level " + level,
                        R.drawable.fruits,
                        0xFF667EEA,
                        0xFF764BA2
                );
        }
    }
}
