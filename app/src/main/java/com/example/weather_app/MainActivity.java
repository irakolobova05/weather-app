package com.example.weather_app;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public class MainActivity extends AppCompatActivity {
    Spinner spinnerCity, spinnerDate;
    Button button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerCity = findViewById(R.id.spinnerCity);
        spinnerDate = findViewById(R.id.spinnerDate);
        button = findViewById(R.id.button);

        Map<String, String> cityMap = new LinkedHashMap<>();
        cityMap.put("Москва", "moscow");
        cityMap.put("Санкт-Петербург", "saint-petersburg");
        cityMap.put("Нижний Новгород", "nizhny-novgorod");
        cityMap.put("Владивосток", "vladivostok");
        cityMap.put("Екатеринбург", "ekaterinburg");
        cityMap.put("Пермь", "perm");
        cityMap.put("Сочи", "sochi");
        cityMap.put("Калининград", "kaliningrad");

        ArrayAdapter<String> cityAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                new ArrayList<>(cityMap.keySet())
        );

        cityAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCity.setAdapter(cityAdapter);

        ArrayList<String> dateList = new ArrayList<>();
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat formatter =
                new SimpleDateFormat("dd MMMM yyyy", new Locale("ru"));

        for (int i = 0; i < 10; i++) {
            dateList.add(formatter.format(calendar.getTime()));
            calendar.add(Calendar.DAY_OF_MONTH, 1);
        }

        ArrayAdapter<String> dateAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                dateList
        );
        dateAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDate.setAdapter(dateAdapter);

        button.setOnClickListener(v -> {
            String selectedCity = spinnerCity.getSelectedItem().toString();
            String cityUrl = cityMap.get(selectedCity);

            int selectedDayPosition = spinnerDate.getSelectedItemPosition();

            String dayUrl;
            if (selectedDayPosition == 0) {
                dayUrl = "today";
            } else {
                dayUrl = "day-" + (selectedDayPosition + 1);
            }

            String url = "https://yandex.ru/pogoda/ru/" + cityUrl + "/details/" + dayUrl;

            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivity(Intent.createChooser(intent, "Открыть ссылку"));
            }
        });
    }
}
