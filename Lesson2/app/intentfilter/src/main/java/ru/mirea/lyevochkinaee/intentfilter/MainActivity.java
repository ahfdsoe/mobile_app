package ru.mirea.lyevochkinaee.intentfilter;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void onClickOpenBrowser(View view) {
        // Неявный вызов для открытия браузера
        Uri webpage = Uri.parse("https://mirea.ru");
        Intent intent = new Intent(Intent.ACTION_VIEW, webpage);
        startActivity(intent);
    }

    public void onClickShareText(View view) {
        // Неявный вызов для отправки текста
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, "MIREA");
        shareIntent.putExtra(Intent.EXTRA_TEXT, "Лёвочкина Екатерина Евгеньевна, РТУ МИРЭА");
        startActivity(Intent.createChooser(shareIntent, "Поделиться через"));
    }
}