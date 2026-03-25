package ru.mirea.lyevochkinaee.multiactivity;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {
    private TextView textViewDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        textViewDisplay = findViewById(R.id.textViewDisplay);

        // Получаем данные из Intent
        String receivedText = getIntent().getStringExtra("USER_TEXT");
        if (receivedText != null) {
            textViewDisplay.setText(receivedText);
        } else {
            textViewDisplay.setText("Данные не получены");
        }
    }
}