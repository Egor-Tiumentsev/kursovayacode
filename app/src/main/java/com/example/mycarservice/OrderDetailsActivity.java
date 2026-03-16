package com.example.mycarservice;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class OrderDetailsActivity extends AppCompatActivity {

    private TextView textClientName, textCarModel, textDescription;
    private EditText editProblemDetails, editPrice;
    private Button btnSaveDetails, btnMarkCompleted;
    private int orderPosition;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_details);

        // Получаем позицию заказа из интента
        orderPosition = getIntent().getIntExtra("order_position", -1);

        if (orderPosition == -1) {
            Toast.makeText(this, "Ошибка: заказ не найден", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        Order currentOrder = AddOrderActivity.ordersList.get(orderPosition);

        // Находим все View
        textClientName = findViewById(R.id.text_client_name);
        textCarModel = findViewById(R.id.text_car_model);
        textDescription = findViewById(R.id.text_description);
        editProblemDetails = findViewById(R.id.edit_problem_details);
        editPrice = findViewById(R.id.edit_price);
        btnSaveDetails = findViewById(R.id.btn_save_details);
        btnMarkCompleted = findViewById(R.id.btn_mark_completed);

        // Заполняем данные с учетом типа заказа
        setupOrderDetails(currentOrder);

        // Обработчик сохранения деталей
        btnSaveDetails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveOrderDetails();
            }
        });

        // Обработчик отметки выполнения
        btnMarkCompleted.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                markOrderCompleted();
            }
        });
    }

    private void setupOrderDetails(Order currentOrder) {
        textClientName.setText("👤 " + currentOrder.getClientName());
        textCarModel.setText("🚗 " + currentOrder.getCarModel());

        if (currentOrder.isClientOrder()) {
            // Для заказов от клиентов показываем полную информацию
            textDescription.setText("🔧 Услуги: " + currentOrder.getSelectedService() +
                    "\n🔩 Запчасти: " + currentOrder.getSelectedParts() +
                    "\n📅 Дата визита: " + currentOrder.getAppointmentDate() +
                    "\n📝 Описание проблемы: " + currentOrder.getProblemDetails());
        } else {
            // Для обычных заказов от механика
            textDescription.setText("🔧 " + currentOrder.getDescription());
        }

        editProblemDetails.setText(currentOrder.getProblemDetails());

        if (currentOrder.getPrice() > 0) {
            editPrice.setText(String.valueOf(currentOrder.getPrice()));
        } else {
            editPrice.setText("");
        }
    }

    private void saveOrderDetails() {
        try {
            String problemDetails = editProblemDetails.getText().toString();
            String priceText = editPrice.getText().toString();

            if (priceText.isEmpty()) {
                Toast.makeText(this, "❌ Введите стоимость", Toast.LENGTH_SHORT).show();
                return;
            }

            double price = Double.parseDouble(priceText);

            Order currentOrder = AddOrderActivity.ordersList.get(orderPosition);
            currentOrder.setProblemDetails(problemDetails);
            currentOrder.setPrice(price);

            Toast.makeText(this, "✅ Детали заказа сохранены!", Toast.LENGTH_SHORT).show();
        } catch (NumberFormatException e) {
            Toast.makeText(this, "❌ Введите корректную стоимость", Toast.LENGTH_SHORT).show();
        }
    }

    private void markOrderCompleted() {
        Order currentOrder = AddOrderActivity.ordersList.get(orderPosition);
        currentOrder.setStatus("Завершено");

        Toast.makeText(this, "✅ Заказ отмечен как завершенный!", Toast.LENGTH_SHORT).show();
        finish();
    }
}