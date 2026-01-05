package uz.gita.learnenglishdaily.activities;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import uz.gita.learnenglishdaily.R;
import uz.gita.learnenglishdaily.utils.SoundManager;
import android.text.InputFilter;


public class UsernameDialog extends Dialog {

    public interface OnUsernameSetListener {
        void onUsernameSet(String username);
    }

    private EditText etUsername;
    private Button btnStart;
    private OnUsernameSetListener listener;

    public UsernameDialog(Context context, OnUsernameSetListener listener) {
        super(context);
        this.listener = listener;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.dialog_username);
        setCancelable(false);

        Window window = getWindow();
        if (window != null) {
            window.setLayout(
                    android.view.ViewGroup.LayoutParams.MATCH_PARENT,
                    android.view.ViewGroup.LayoutParams.WRAP_CONTENT
            );
            window.setBackgroundDrawableResource(android.R.color.transparent);
        }

        etUsername = findViewById(R.id.etUsername);
        btnStart = findViewById(R.id.btnStart);
        etUsername.setFilters(new InputFilter[]{
                new InputFilter.LengthFilter(13)
        });


        btnStart.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();

            if (username.length() < 3) {
                Toast.makeText(getContext(),
                        "Ism kamida 3 ta harfdan iborat bo‘lishi kerak",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            SoundManager.getInstance(getContext()).playClickSound();

            if (listener != null) {
                listener.onUsernameSet(username);
            }
            dismiss();
        });

    }
}