package com.example.mycarservice;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class TrackingActivity extends AppCompatActivity {

    private ProgressBar progressBar;
    private TextView textStatus, textProgress, textEstimateTime, textCarInfo, textClientInfo;
    private TextView textServices, textParts, textStartDate, textCurrentStage;
    private ImageView imageCar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tracking);

        progressBar = findViewById(R.id.progress_bar);
        textStatus = findViewById(R.id.text_status);
        textProgress = findViewById(R.id.text_progress);
        textEstimateTime = findViewById(R.id.text_estimate_time);
        textCarInfo = findViewById(R.id.text_car_info);
        textClientInfo = findViewById(R.id.text_client_info);
        textServices = findViewById(R.id.text_services);
        textParts = findViewById(R.id.text_parts);
        textStartDate = findViewById(R.id.text_start_date);
        textCurrentStage = findViewById(R.id.text_current_stage);
        imageCar = findViewById(R.id.image_car);

        setupTracking();
    }

    private void setupTracking() {
        // Получаем последний заказ из списка
        if (!AddOrderActivity.ordersList.isEmpty()) {
            Order lastOrder = AddOrderActivity.ordersList.get(AddOrderActivity.ordersList.size() - 1);

            // Устанавливаем информацию из заказа
            textClientInfo.setText("👤 " + lastOrder.getClientName());
            textCarInfo.setText("🚗 " + lastOrder.getCarModel());

            if (lastOrder.getSelectedService() != null) {
                textServices.setText("🔧 " + lastOrder.getSelectedService());
            }

            if (lastOrder.getSelectedParts() != null) {
                textParts.setText("🔩 " + lastOrder.getSelectedParts());
            }

            // Устанавливаем дату начала работ
            String currentDate = new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(new Date());
            textStartDate.setText("📅 Начало работ: " + currentDate);
        }

        // Имитация прогресса ремонта
        int progress = 65; // 65% выполнено
        progressBar.setProgress(progress);

        String status = "";
        String estimate = "";
        String currentStage = "";
        int carImageResource = android.R.drawable.ic_menu_save;

        if (progress < 25) {
            status = "🔍 Диагностика";
            estimate = "Осталось: 2-3 часа";
            currentStage = "• Осмотр автомобиля ✅\n• Компьютерная диагностика 🔄\n• Составление сметы ⏳";
            carImageResource = android.R.drawable.ic_menu_report_image;
        } else if (progress < 50) {
            status = "🔧 Разборка и анализ";
            estimate = "Осталось: 4-5 часов";
            currentStage = "• Диагностика ✅\n• Разборка узлов 🔄\n• Заказ запчастей ⏳";
            carImageResource = android.R.drawable.ic_menu_edit;
        } else if (progress < 75) {
            status = "🛠️ Замена запчастей";
            estimate = "Осталось: 2-3 часа";
            currentStage = "• Разборка ✅\n• Замена деталей 🔄\n• Сборка ⏳";
            carImageResource = android.R.drawable.ic_menu_save;
        } else if (progress < 90) {
            status = "⚡ Сборка и тестирование";
            estimate = "Осталось: 1-2 часа";
            currentStage = "• Замена запчастей ✅\n• Сборка автомобиля 🔄\n• Тестирование систем ⏳";
            carImageResource = android.R.drawable.ic_menu_preferences;
        } else {
            status = "🎉 Готово к выдаче!";
            estimate = "Можете забирать!";
            currentStage = "• Все работы завершены ✅\n• Автомобиль протестирован ✅\n• Готов к выдаче ✅";
            carImageResource = android.R.drawable.ic_menu_upload;
        }

        textStatus.setText(status);
        textProgress.setText("Выполнено: " + progress + "%");
        textEstimateTime.setText("⏱️ " + estimate);
        textCurrentStage.setText(currentStage);
        imageCar.setImageResource(carImageResource);
    }
}