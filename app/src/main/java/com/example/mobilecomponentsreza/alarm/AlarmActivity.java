package com.example.mobilecomponentsreza.alarm;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mobilecomponentsreza.R;
import java.util.Calendar;

public class AlarmActivity extends AppCompatActivity {
    Button btnSet;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alarm);

        btnSet = findViewById(R.id.btnSetAlarm);

        btnSet.setOnClickListener(v -> showTimePicker());
    }

    private void showTimePicker() {
        // Ambil waktu saat ini
        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);

        // Tampilkan dialog time picker
        TimePickerDialog tpd = new TimePickerDialog(
                this,
                (view, selectedHour, selectedMinute) -> {
                    calendar.set(Calendar.HOUR_OF_DAY, selectedHour);
                    calendar.set(Calendar.MINUTE, selectedMinute);
                    calendar.set(Calendar.SECOND, 0);
                    setAlarm(calendar);
                },
                hour,
                minute,
                true
        );
        tpd.setTitle("Pilih Waktu Alarm");
        tpd.show();
    }

    private void setAlarm(Calendar targetTime) {
        Intent intent = new Intent(this, AlarmReceiver.class);
        PendingIntent pi = PendingIntent.getBroadcast(
                this,
                0,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        AlarmManager am = (AlarmManager) getSystemService(ALARM_SERVICE);
        if (am != null) {
            am.setExact(AlarmManager.RTC_WAKEUP, targetTime.getTimeInMillis(), pi);
            Toast.makeText(this, "Alarm disetel untuk " + targetTime.getTime(), Toast.LENGTH_SHORT).show();
        }
    }
}