package com.example.nuorderingsystemabarquez;

import android.content.res.ColorStateList;
import android.os.Bundle;

import com.google.android.material.button.MaterialButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class ShareOrder extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_share_order);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        MaterialButton chooseAppButton = findViewById(R.id.optionChooseApp);
        MaterialButton messagesButton = findViewById(R.id.optionMessages);
        MaterialButton emailButton = findViewById(R.id.optionEmail);
        MaterialButton otherAppsButton = findViewById(R.id.optionOtherApps);

        MaterialButton[] appButtons = {
                chooseAppButton,
                messagesButton,
                emailButton,
                otherAppsButton
        };

        for (MaterialButton button : appButtons) {
            button.setOnClickListener(view -> selectOption(button, appButtons));
        }
    }

    private void selectOption(
            MaterialButton selected,
            MaterialButton... options
    ) {
        for (MaterialButton option : options) {
            boolean isSelected = option == selected;
            int backgroundColor = getColor(isSelected ? R.color.nu_gold : R.color.nu_blue);
            int textColor = getColor(isSelected ? R.color.nu_blue : R.color.white);
            option.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
            option.setTextColor(textColor);
        }
    }
}