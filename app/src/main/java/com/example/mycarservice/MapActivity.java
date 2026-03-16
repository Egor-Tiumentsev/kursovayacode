package com.example.mycarservice;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MapActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map);

        TextView textMapInfo = findViewById(R.id.text_map_info);
        Button btnNavigation = findViewById(R.id.btn_navigation);

        textMapInfo.setText("🗺️ Карта автосервисов\n\n" +
                "🏢 Автосервис 'Профи'\n" +
                "📍 ул. Ленина, 123\n" +
                "📊 🟢 Мало клиентов\n" +
                "⏰ 8:00-20:00\n\n" +
                "🏢 CAR Service Center\n" +
                "📍 пр. Мира, 45\n" +
                "📊 🟡 Средняя загрузка\n" +
                "⏰ 9:00-21:00");

        btnNavigation.setOnClickListener(v -> {
            Toast.makeText(this, "🚗 Навигация до ближайшего сервиса", Toast.LENGTH_SHORT).show();
        });
    }
}