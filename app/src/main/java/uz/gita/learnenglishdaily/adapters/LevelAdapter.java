package uz.gita.learnenglishdaily.adapters;


import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;


import java.util.List;

import uz.gita.learnenglishdaily.R;
import uz.gita.learnenglishdaily.utils.AnimationUtils;
import uz.gita.learnenglishdaily.utils.LevelConfig;

public class LevelAdapter extends RecyclerView.Adapter<LevelAdapter.LevelViewHolder> {

    public interface OnLevelClickListener {
        void onLevelClick(int level);
    }

    private Context context;
    private List<Integer> levels;
    private int currentLevel;
    private OnLevelClickListener listener;

    public LevelAdapter(Context context, List<Integer> levels, int currentLevel, OnLevelClickListener listener) {
        this.context = context;
        this.levels = levels;
        this.currentLevel = currentLevel;
        this.listener = listener;
    }

    @NonNull
    @Override
    public LevelViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_level, parent, false);
        return new LevelViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LevelViewHolder holder, int position) {
        int level = levels.get(position);
        LevelConfig.LevelInfo levelInfo = LevelConfig.getLevelInfo(level);

        holder.tvLevelNumber.setText("Level " + level);
        holder.tvLevelTitle.setText(levelInfo.title);
        holder.ivLevelIcon.setImageResource(levelInfo.iconResId);

        // Set gradient background
        GradientDrawable gradient = new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{levelInfo.startColor, levelInfo.endColor}
        );
        gradient.setCornerRadius(72f);
        holder.viewBackground.setBackground(gradient);

        boolean isUnlocked = level <= currentLevel;

        if (isUnlocked) {
            holder.lockOverlay.setVisibility(View.GONE);
            holder.ivLevelIcon.setAlpha(1.0f);
            holder.ivLevelIcon.setColorFilter(null);

            holder.cardView.setOnClickListener(v -> {
                AnimationUtils.bounce(holder.cardView);
                listener.onLevelClick(level);
            });
        } else {
            holder.lockOverlay.setVisibility(View.VISIBLE);
            holder.ivLevelIcon.setAlpha(0.3f);

            ColorMatrix matrix = new ColorMatrix();
            matrix.setSaturation(0);
            ColorMatrixColorFilter filter = new ColorMatrixColorFilter(matrix);
            holder.ivLevelIcon.setColorFilter(filter);

            holder.cardView.setOnClickListener(null);
        }

        AnimationUtils.fadeIn(holder.cardView, 300 + (position * 50));
    }

    @Override
    public int getItemCount() {
        return levels.size();
    }

    public void updateCurrentLevel(int newLevel) {
        this.currentLevel = newLevel;
        notifyDataSetChanged();
    }

    static class LevelViewHolder extends RecyclerView.ViewHolder {
        MaterialCardView cardView;
        View viewBackground;
        TextView tvLevelNumber, tvLevelTitle;
        ImageView ivLevelIcon;
        FrameLayout lockOverlay;

        LevelViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = (MaterialCardView) itemView;
            viewBackground = itemView.findViewById(R.id.viewBackground);
            tvLevelNumber = itemView.findViewById(R.id.tvLevelNumber);
            tvLevelTitle = itemView.findViewById(R.id.tvLevelTitle);
            ivLevelIcon = itemView.findViewById(R.id.ivLevelIcon);
            lockOverlay = itemView.findViewById(R.id.lockOverlay);
        }
    }
}