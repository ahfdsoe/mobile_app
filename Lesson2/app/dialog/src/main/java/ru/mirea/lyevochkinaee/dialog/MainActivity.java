package ru.mirea.lyevochkinaee.dialog;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    // Метод для вызова AlertDialog
    public void onClickAlertDialog(View view) {
        MyDialogFragment dialogFragment = new MyDialogFragment();
        dialogFragment.show(getSupportFragmentManager(), "alert_dialog");
    }

    // Метод для вызова TimePickerDialog
    public void onClickTimePicker(View view) {
        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(this,
                (view1, hourOfDay, minute1) -> {
                    String time = hourOfDay + ":" + minute1;
                    Toast.makeText(this, "Выбрано время: " + time, Toast.LENGTH_SHORT).show();
                }, hour, minute, true);
        timePickerDialog.show();
    }

    // Метод для вызова DatePickerDialog
    public void onClickDatePicker(View view) {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view1, year1, month1, dayOfMonth) -> {
                    String date = dayOfMonth + "/" + (month1 + 1) + "/" + year1;
                    Toast.makeText(this, "Выбрана дата: " + date, Toast.LENGTH_SHORT).show();
                }, year, month, day);
        datePickerDialog.show();
    }

    // Метод для вызова ProgressDialog (через AlertDialog.Builder)
    public void onClickProgressDialog(View view) {
        MyProgressDialogFragment progressDialog = new MyProgressDialogFragment();
        progressDialog.show(getSupportFragmentManager(), "progress_dialog");
    }

    // Методы для обработки кнопок AlertDialog
    public void onOkClicked() {
        Toast.makeText(this, "Нажато 'Иду дальше'", Toast.LENGTH_SHORT).show();
    }

    public void onNeutralClicked() {
        Toast.makeText(this, "Нажато 'На паузу'", Toast.LENGTH_SHORT).show();
    }

    public void onCancelClicked() {
        Toast.makeText(this, "Нажато 'Нет'", Toast.LENGTH_SHORT).show();
    }
}