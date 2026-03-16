package com.example.mycarservice;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import java.util.ArrayList;

public class AddOrderActivity extends AppCompatActivity {

    private EditText editClientName, editCarModel, editDescription;
    private Button btnSelectServices, btnSelectParts, btnSaveOrder;
    private TextView textSelectedServices, textSelectedParts;

    public static ArrayList<Order> ordersList = new ArrayList<>();

    private ArrayList<String> selectedServicesList = new ArrayList<>();
    private ArrayList<String> selectedPartsList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_order);

        editClientName = findViewById(R.id.edit_client_name);
        editCarModel = findViewById(R.id.edit_car_model);
        editDescription = findViewById(R.id.edit_description);
        btnSelectServices = findViewById(R.id.btn_select_services);
        btnSelectParts = findViewById(R.id.btn_select_parts);
        btnSaveOrder = findViewById(R.id.btn_save_order);
        textSelectedServices = findViewById(R.id.text_selected_services);
        textSelectedParts = findViewById(R.id.text_selected_parts);

        btnSelectServices.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showServicesDialog();
            }
        });

        btnSelectParts.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showPartsDialog();
            }
        });

        btnSaveOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveOrder();
            }
        });
    }

    private void showServicesDialog() {
        final String[] services = {
                "Замена моторного масла", "Замена тормозных колодок", "Замена воздушного фильтра",
                "Замена салонного фильтра", "Диагностика двигателя", "Компьютерная диагностика",
                "Шиномонтаж", "Балансировка колес", "Развал-схождение", "Ремонт подвески",
                "Замена амортизаторов", "Замена аккумулятора", "Замена свечей зажигания",
                "Промывка инжектора", "Замена ремня ГРМ", "Чистка кондиционера"
        };

        final boolean[] checkedItems = new boolean[services.length];
        for (int i = 0; i < services.length; i++) {
            checkedItems[i] = selectedServicesList.contains(services[i]);
        }

        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setTitle("🔧 Выберите услуги")
                .setMultiChoiceItems(services, checkedItems,
                        new android.content.DialogInterface.OnMultiChoiceClickListener() {
                            @Override
                            public void onClick(android.content.DialogInterface dialog, int which, boolean isChecked) {
                                checkedItems[which] = isChecked;
                            }
                        })
                .setPositiveButton("Готово", new android.content.DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(android.content.DialogInterface dialog, int id) {
                        selectedServicesList.clear();
                        for (int i = 0; i < checkedItems.length; i++) {
                            if (checkedItems[i]) {
                                selectedServicesList.add(services[i]);
                            }
                        }
                        updateSelectedServicesText();
                    }
                })
                .setNegativeButton("Отмена", null);

        builder.create().show();
    }

    private void showPartsDialog() {
        final String[] parts = {
                "Моторное масло 5W-30", "Тормозные колодки", "Тормозные диски",
                "Воздушный фильтр", "Салонный фильтр", "Свечи зажигания",
                "Аккумулятор", "Амортизаторы", "Шины", "Ремень ГРМ",
                "Тормозная жидкость", "Антифриз", "Щетки стеклоочистителя"
        };

        final boolean[] checkedItems = new boolean[parts.length];
        for (int i = 0; i < parts.length; i++) {
            checkedItems[i] = selectedPartsList.contains(parts[i]);
        }

        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setTitle("🔩 Выберите запчасти")
                .setMultiChoiceItems(parts, checkedItems,
                        new android.content.DialogInterface.OnMultiChoiceClickListener() {
                            @Override
                            public void onClick(android.content.DialogInterface dialog, int which, boolean isChecked) {
                                checkedItems[which] = isChecked;
                            }
                        })
                .setPositiveButton("Готово", new android.content.DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(android.content.DialogInterface dialog, int id) {
                        selectedPartsList.clear();
                        for (int i = 0; i < checkedItems.length; i++) {
                            if (checkedItems[i]) {
                                selectedPartsList.add(parts[i]);
                            }
                        }
                        updateSelectedPartsText();
                    }
                })
                .setNegativeButton("Отмена", null);

        builder.create().show();
    }

    private void updateSelectedServicesText() {
        if (selectedServicesList.isEmpty()) {
            textSelectedServices.setText("🔧 Услуги: не выбраны");
        } else {
            textSelectedServices.setText("🔧 Услуги (" + selectedServicesList.size() + "): " +
                    android.text.TextUtils.join(", ", selectedServicesList));
        }
    }

    private void updateSelectedPartsText() {
        if (selectedPartsList.isEmpty()) {
            textSelectedParts.setText("🔩 Запчасти: не выбраны");
        } else {
            textSelectedParts.setText("🔩 Запчасти (" + selectedPartsList.size() + "): " +
                    android.text.TextUtils.join(", ", selectedPartsList));
        }
    }

    private void saveOrder() {
        String clientName = editClientName.getText().toString();
        String carModel = editCarModel.getText().toString();
        String description = editDescription.getText().toString();

        if (clientName.isEmpty() || carModel.isEmpty() || description.isEmpty()) {
            Toast.makeText(this, "❌ Заполните все поля!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Создаем заказ
        Order newOrder = new Order(clientName, carModel, description);

        // Добавляем выбранные услуги и запчасти если есть
        if (!selectedServicesList.isEmpty()) {
            newOrder.setSelectedService(android.text.TextUtils.join(", ", selectedServicesList));
        }
        if (!selectedPartsList.isEmpty()) {
            newOrder.setSelectedParts(android.text.TextUtils.join(", ", selectedPartsList));
        }

        ordersList.add(newOrder);

        Toast.makeText(this,
                "✅ Заказ создан для клиента: " + clientName +
                        "\nАвтомобиль: " + carModel,
                Toast.LENGTH_LONG).show();

        // Очищаем форму
        editClientName.setText("");
        editCarModel.setText("");
        editDescription.setText("");
        selectedServicesList.clear();
        selectedPartsList.clear();
        updateSelectedServicesText();
        updateSelectedPartsText();

        // Возвращаемся к списку заказов
        finish();
    }
}