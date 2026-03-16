package com.example.mycarservice;

import androidx.appcompat.app.AppCompatActivity;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import java.util.*;

public class ClientActivity extends AppCompatActivity {

    private Spinner carBrandSpinner;
    private Button btnSelectServices, btnSelectParts;
    private TextView textTotalPrice, textSelectedDate, textSelectedServices, textSelectedParts;
    private Button btnCalculate, btnSelectDate, btnPlaceOrder;
    private EditText editClientName, editClientCarModel, editProblemDescription;
    private LinearLayout layoutOrderDetails;

    // Добавляем кнопки для новых функций
    private Button btnMap, btnChat, btnTracking, btnReviews, btnPayment, btnHistory, btnReminders;

    private HashMap<String, Double> servicePrices = new HashMap<>();
    private HashMap<String, Double> partPrices = new HashMap<>();

    private double totalPrice = 0.0;
    private String selectedDate = "";
    private List<String> selectedServicesList = new ArrayList<>();
    private List<String> selectedPartsList = new ArrayList<>();

    // Данные пользователя для передачи в трекинг
    private String currentClientName = "";
    private String currentCarModel = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_client);

        initPriceDatabase();
        setupUI();
    }

    private void initPriceDatabase() {
        // Цены на услуги
        servicePrices.put("Замена моторного масла", 1500.0);
        servicePrices.put("Замена тормозных колодок", 3000.0);
        servicePrices.put("Замена воздушного фильтра", 800.0);
        servicePrices.put("Замена салонного фильтра", 700.0);
        servicePrices.put("Диагностика двигателя", 2500.0);
        servicePrices.put("Компьютерная диагностика", 1800.0);
        servicePrices.put("Шиномонтаж (4 колеса)", 2000.0);
        servicePrices.put("Балансировка колес", 1500.0);
        servicePrices.put("Развал-схождение", 3000.0);
        servicePrices.put("Ремонт подвески", 5000.0);

        // Цены на запчасти
        partPrices.put("Моторное масло 5W-30 (4л)", 2500.0);
        partPrices.put("Тормозные колодки передние", 4000.0);
        partPrices.put("Тормозные диски передние", 6000.0);
        partPrices.put("Воздушный фильтр", 800.0);
        partPrices.put("Салонный фильтр", 700.0);
        partPrices.put("Свечи зажигания (комплект)", 1800.0);
        partPrices.put("Аккумулятор 60Ah", 5000.0);
        partPrices.put("Амортизатор передний", 4000.0);
        partPrices.put("Шины 205/55 R16", 12000.0);
    }

    private void setupUI() {
        // Существующие элементы
        carBrandSpinner = findViewById(R.id.car_brand_spinner);
        btnSelectServices = findViewById(R.id.btn_select_services);
        btnSelectParts = findViewById(R.id.btn_select_parts);
        textTotalPrice = findViewById(R.id.text_total_price);
        btnCalculate = findViewById(R.id.btn_calculate);
        btnSelectDate = findViewById(R.id.btn_select_date);
        btnPlaceOrder = findViewById(R.id.btn_place_order);
        textSelectedDate = findViewById(R.id.text_selected_date);
        textSelectedServices = findViewById(R.id.text_selected_services);
        textSelectedParts = findViewById(R.id.text_selected_parts);
        editClientName = findViewById(R.id.edit_client_name);
        editClientCarModel = findViewById(R.id.edit_client_car_model);
        editProblemDescription = findViewById(R.id.edit_problem_description);
        layoutOrderDetails = findViewById(R.id.layout_order_details);

        // Новые кнопки
        btnMap = findViewById(R.id.btn_map);
        btnChat = findViewById(R.id.btn_chat);
        btnTracking = findViewById(R.id.btn_tracking);
        btnReviews = findViewById(R.id.btn_reviews);
        btnPayment = findViewById(R.id.btn_payment);
        btnHistory = findViewById(R.id.btn_history);
        btnReminders = findViewById(R.id.btn_reminders);

        layoutOrderDetails.setVisibility(View.GONE);

        setupSpinners();

        // Обработчики для новых кнопок
        btnMap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ClientActivity.this, MapActivity.class));
            }
        });

        btnChat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ClientActivity.this, ChatActivity.class));
            }
        });

        btnTracking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Передаем данные пользователя в трекинг
                Intent intent = new Intent(ClientActivity.this, TrackingActivity.class);
                intent.putExtra("client_name", currentClientName);
                intent.putExtra("car_model", currentCarModel);
                intent.putExtra("services", selectedServicesList.toArray(new String[0]));
                intent.putExtra("parts", selectedPartsList.toArray(new String[0]));
                startActivity(intent);
            }
        });

        btnReviews.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ClientActivity.this, ReviewActivity.class));
            }
        });

        btnPayment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ClientActivity.this, PaymentActivity.class));
            }
        });

        btnHistory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ClientActivity.this, "История заказов скоро будет доступна", Toast.LENGTH_SHORT).show();
            }
        });

        btnReminders.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ClientActivity.this, "Напоминания о ТО скоро будут доступны", Toast.LENGTH_SHORT).show();
            }
        });

        // Остальные обработчики остаются без изменений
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

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateTotalPrice();
            }
        });

        btnSelectDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePicker();
            }
        });

        btnPlaceOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                placeOrder();
            }
        });
    }

    private void setupSpinners() {
        String[] brands = {"Выберите марку", "Toyota", "Honda", "BMW", "Mercedes-Benz",
                "Audi", "Volkswagen", "Ford", "Hyundai", "Kia", "Nissan"};
        ArrayAdapter<String> brandAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, brands);
        brandAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        carBrandSpinner.setAdapter(brandAdapter);
    }

    private void showServicesDialog() {
        final List<String> servicesList = new ArrayList<>(servicePrices.keySet());
        final boolean[] checkedItems = new boolean[servicesList.size()];

        for (int i = 0; i < servicesList.size(); i++) {
            checkedItems[i] = selectedServicesList.contains(servicesList.get(i));
        }

        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setTitle("🔧 Выберите услуги")
                .setMultiChoiceItems(servicesList.toArray(new String[0]), checkedItems,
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
                                selectedServicesList.add(servicesList.get(i));
                            }
                        }
                        updateSelectedServicesText();
                    }
                })
                .setNegativeButton("Отмена", null);

        androidx.appcompat.app.AlertDialog dialog = builder.create();
        dialog.show();
    }

    private void showPartsDialog() {
        final List<String> partsList = new ArrayList<>(partPrices.keySet());
        final boolean[] checkedItems = new boolean[partsList.size()];

        for (int i = 0; i < partsList.size(); i++) {
            checkedItems[i] = selectedPartsList.contains(partsList.get(i));
        }

        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setTitle("🔩 Выберите запчасти")
                .setMultiChoiceItems(partsList.toArray(new String[0]), checkedItems,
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
                                selectedPartsList.add(partsList.get(i));
                            }
                        }
                        updateSelectedPartsText();
                    }
                })
                .setNegativeButton("Отмена", null);

        androidx.appcompat.app.AlertDialog dialog = builder.create();
        dialog.show();
    }

    private void updateSelectedServicesText() {
        if (selectedServicesList.isEmpty()) {
            textSelectedServices.setText("🔧 Услуги: не выбраны");
        } else {
            textSelectedServices.setText("🔧 Услуги (" + selectedServicesList.size() + "): " +
                    String.join(", ", selectedServicesList));
        }
    }

    private void updateSelectedPartsText() {
        if (selectedPartsList.isEmpty()) {
            textSelectedParts.setText("🔩 Запчасти: не выбраны");
        } else {
            textSelectedParts.setText("🔩 Запчасти (" + selectedPartsList.size() + "): " +
                    String.join(", ", selectedPartsList));
        }
    }

    private void calculateTotalPrice() {
        totalPrice = 0.0;

        for (String service : selectedServicesList) {
            totalPrice += servicePrices.get(service);
        }

        for (String part : selectedPartsList) {
            totalPrice += partPrices.get(part);
        }

        if (totalPrice > 0) {
            textTotalPrice.setText("💰 Общая стоимость: " + totalPrice + " руб");
            layoutOrderDetails.setVisibility(View.VISIBLE);
        } else {
            textTotalPrice.setText("❌ Выберите услуги или запчасти");
            layoutOrderDetails.setVisibility(View.GONE);
        }
    }

    private void showDatePicker() {
        final Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                        selectedDate = dayOfMonth + "." + (month + 1) + "." + year;
                        textSelectedDate.setText("📅 Выбранная дата: " + selectedDate);
                    }
                },
                year, month, day
        );

        calendar.add(Calendar.DAY_OF_MONTH, 1);
        datePickerDialog.getDatePicker().setMinDate(calendar.getTimeInMillis());
        calendar.add(Calendar.DAY_OF_MONTH, 30);
        datePickerDialog.getDatePicker().setMaxDate(calendar.getTimeInMillis());

        datePickerDialog.show();
    }

    private void placeOrder() {
        String clientName = editClientName.getText().toString();
        String carBrand = carBrandSpinner.getSelectedItem().toString();
        String carModel = editClientCarModel.getText().toString();
        String problemDescription = editProblemDescription.getText().toString();

        if (clientName.isEmpty() || carModel.isEmpty()) {
            Toast.makeText(this, "❌ Введите ваше имя и модель автомобиля", Toast.LENGTH_SHORT).show();
            return;
        }

        if ("Выберите марку".equals(carBrand)) {
            Toast.makeText(this, "❌ Выберите марку автомобиля", Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedServicesList.isEmpty() && selectedPartsList.isEmpty()) {
            Toast.makeText(this, "❌ Выберите услуги или запчасти", Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedDate.isEmpty()) {
            Toast.makeText(this, "❌ Выберите дату визита", Toast.LENGTH_SHORT).show();
            return;
        }

        if (problemDescription.isEmpty()) {
            Toast.makeText(this, "❌ Опишите проблему", Toast.LENGTH_SHORT).show();
            return;
        }

        // Сохраняем данные пользователя для трекинга
        currentClientName = clientName;
        currentCarModel = carBrand + " " + carModel;

        String fullCarModel = currentCarModel;
        String services = String.join(", ", selectedServicesList);
        String parts = String.join(", ", selectedPartsList);

        Order clientOrder = new Order(clientName, fullCarModel, services, parts, totalPrice, selectedDate);
        clientOrder.setProblemDetails(problemDescription);

        AddOrderActivity.ordersList.add(clientOrder);

        String confirmation = "✅ Заказ оформлен!\n\n" +
                "👤 Клиент: " + clientName + "\n" +
                "🚗 Авто: " + fullCarModel + "\n" +
                "🔧 Услуги (" + selectedServicesList.size() + ")\n" +
                "🔩 Запчасти (" + selectedPartsList.size() + ")\n" +
                "💰 Стоимость: " + totalPrice + " руб\n" +
                "📅 Дата визита: " + selectedDate + "\n\n" +
                "Теперь вы можете отслеживать статус ремонта!";

        Toast.makeText(this, confirmation, Toast.LENGTH_LONG).show();
        resetForm();
    }

    private void resetForm() {
        editClientName.setText("");
        editClientCarModel.setText("");
        carBrandSpinner.setSelection(0);
        editProblemDescription.setText("");

        selectedServicesList.clear();
        selectedPartsList.clear();
        updateSelectedServicesText();
        updateSelectedPartsText();

        textTotalPrice.setText("💰 Выберите услуги для расчета");
        textSelectedDate.setText("📅 Дата не выбрана");
        layoutOrderDetails.setVisibility(View.GONE);
        totalPrice = 0.0;
        selectedDate = "";
    }
}