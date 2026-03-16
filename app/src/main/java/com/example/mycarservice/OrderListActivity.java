package com.example.mycarservice;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

public class OrderListActivity extends AppCompatActivity {

    private ListView listViewOrders;
    private TextView emptyText, textActiveOrders, textCompletedOrders;
    private ArrayAdapter<Order> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_list);

        listViewOrders = findViewById(R.id.listview_orders);
        emptyText = findViewById(R.id.empty_text);
        textActiveOrders = findViewById(R.id.text_active_orders);
        textCompletedOrders = findViewById(R.id.text_completed_orders);

        updateStatistics();
        updateEmptyState();

        // Адаптер для списка
        adapter = new ArrayAdapter<Order>(this, R.layout.order_list_item, AddOrderActivity.ordersList) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                if (convertView == null) {
                    convertView = getLayoutInflater().inflate(R.layout.order_list_item, parent, false);
                }

                Order order = getItem(position);

                TextView textOrder = convertView.findViewById(R.id.text_order);
                TextView textStatus = convertView.findViewById(R.id.text_status);
                TextView textPrice = convertView.findViewById(R.id.text_price);
                TextView textType = convertView.findViewById(R.id.text_type);

                // Отображаем информацию в зависимости от типа заказа
                if (order.isClientOrder()) {
                    textOrder.setText("👤 " + order.getClientName() +
                            "\n🚗 " + order.getCarModel() +
                            "\n🔧 " + order.getSelectedService() +
                            "\n📅 " + order.getAppointmentDate());
                    textType.setText("👨‍💼 Клиент");
                    textType.setVisibility(View.VISIBLE);
                } else {
                    textOrder.setText("👤 " + order.getClientName() + "\n🚗 " + order.getCarModel());
                    textType.setVisibility(View.GONE);
                }

                textStatus.setText(order.getStatus());

                if (order.getPrice() > 0) {
                    textPrice.setText("💰 " + order.getPrice() + " руб");
                    textPrice.setVisibility(View.VISIBLE);
                } else {
                    textPrice.setVisibility(View.GONE);
                }

                // Цвет статуса
                if ("Завершено".equals(order.getStatus())) {
                    textStatus.setBackgroundColor(0xFF81C784); // зеленый
                } else {
                    textStatus.setBackgroundColor(0xFFFFB74D); // оранжевый
                }

                return convertView;
            }
        };

        listViewOrders.setAdapter(adapter);

        listViewOrders.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent = new Intent(OrderListActivity.this, OrderDetailsActivity.class);
                intent.putExtra("order_position", position);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
            updateStatistics();
            updateEmptyState();
        }
    }

    private void updateStatistics() {
        int activeCount = 0;
        int completedCount = 0;

        for (Order order : AddOrderActivity.ordersList) {
            if ("Завершено".equals(order.getStatus())) {
                completedCount++;
            } else {
                activeCount++;
            }
        }

        textActiveOrders.setText(String.valueOf(activeCount));
        textCompletedOrders.setText(String.valueOf(completedCount));
    }

    private void updateEmptyState() {
        if (AddOrderActivity.ordersList.isEmpty()) {
            emptyText.setVisibility(View.VISIBLE);
            listViewOrders.setVisibility(View.GONE);
        } else {
            emptyText.setVisibility(View.GONE);
            listViewOrders.setVisibility(View.VISIBLE);
        }
    }
}