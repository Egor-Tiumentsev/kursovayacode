package com.example.mycarservice;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;

public class ChatActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private EditText editMessage;
    private ImageButton btnSend, btnAttach;
    private List<ChatMessage> messageList = new ArrayList<>();
    private ChatAdapter adapter;

    // Внутренний класс ChatMessage
    public static class ChatMessage {
        private String sender;
        private String message;
        private long timestamp;
        private boolean isUser;

        public ChatMessage(String sender, String message, long timestamp, boolean isUser) {
            this.sender = sender;
            this.message = message;
            this.timestamp = timestamp;
            this.isUser = isUser;
        }

        // Геттеры
        public String getSender() { return sender; }
        public String getMessage() { return message; }
        public long getTimestamp() { return timestamp; }
        public boolean isUser() { return isUser; }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        recyclerView = findViewById(R.id.recycler_chat);
        editMessage = findViewById(R.id.edit_message);
        btnSend = findViewById(R.id.btn_send);
        btnAttach = findViewById(R.id.btn_attach);

        // Настройка RecyclerView
        adapter = new ChatAdapter(messageList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // Добавляем приветственное сообщение
        messageList.add(new ChatMessage("Механик", "Здравствуйте! Чем могу помочь?",
                System.currentTimeMillis(), false));
        adapter.notifyDataSetChanged();

        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendMessage();
            }
        });

        btnAttach.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                attachPhoto();
            }
        });
    }

    private void sendMessage() {
        String message = editMessage.getText().toString().trim();
        if (!message.isEmpty()) {
            // Сообщение от клиента
            messageList.add(new ChatMessage("Вы", message, System.currentTimeMillis(), true));
            adapter.notifyDataSetChanged();
            editMessage.setText("");
            recyclerView.scrollToPosition(messageList.size() - 1);

            // Имитация ответа механика
            simulateMechanicResponse(message);
        }
    }

    private void simulateMechanicResponse(String userMessage) {
        // Имитация ответа механика через 2 секунды
        new android.os.Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                String response = getMechanicResponse(userMessage.toLowerCase());
                messageList.add(new ChatMessage("Механик", response, System.currentTimeMillis(), false));
                adapter.notifyDataSetChanged();
                recyclerView.scrollToPosition(messageList.size() - 1);
            }
        }, 2000);
    }

    private String getMechanicResponse(String message) {
        if (message.contains("стоимость") || message.contains("цена")) {
            return "Стоимость зависит от объема работ. Могу сделать точный расчет после диагностики.";
        } else if (message.contains("время") || message.contains("когда") || message.contains("сколько времени")) {
            return "Мы работаем с 8:00 до 20:00. Можем записать вас на удобное время.";
        } else if (message.contains("запчасти") || message.contains("детали")) {
            return "У нас есть оригинальные запчасти и аналоги. Все в наличии или под заказ 1-2 дня.";
        } else if (message.contains("диагностика") || message.contains("проверить")) {
            return "Диагностика занимает 30-60 минут. Стоимость от 1500 руб. Выявляем все неисправности.";
        } else if (message.contains("масло") || message.contains("замена масла")) {
            return "Рекомендую замену масла каждые 10-15 тыс. км. У нас синтетическое масло от 2500 руб.";
        } else if (message.contains("тормоз") || message.contains("тормоза")) {
            return "Проверим тормозную систему бесплатно. Замена колодок от 3000 руб.";
        } else if (message.contains("шины") || message.contains("колеса") || message.contains("резина")) {
            return "Шиномонтаж 4 колес - 2000 руб. Есть зимние и летние шины в наличии.";
        } else if (message.contains("аккумулятор") || message.contains("батарея")) {
            return "Проверим заряд аккумулятора бесплатно. Замена от 1500 руб + стоимость аккумулятора.";
        } else if (message.contains("кондиционер") || message.contains("климат")) {
            return "Чистка и заправка кондиционера - 2500 руб. Диагностика системы бесплатно.";
        } else if (message.contains("срочно") || message.contains("быстро") || message.contains("срочный")) {
            return "Понимаю! Можем принять вас вне очереди за доплату 20% к стоимости работ.";
        } else if (message.contains("гарантия") || message.contains("гарантий")) {
            return "Даем гарантию 1 год на все работы и 6 месяцев на запчасти.";
        } else if (message.contains("записаться") || message.contains("запись")) {
            return "Могу записать вас на завтра с 10:00. Какое время вам удобно?";
        } else if (message.contains("адрес") || message.contains("где") || message.contains("location")) {
            return "Мы находимся по адресу: ул. Ленина, 123. Работаем без выходных!";
        } else if (message.contains("оплата") || message.contains("карта") || message.contains("нал")) {
            return "Принимаем наличные, карты, Google Pay. Есть рассрочка на 3-6 месяцев.";
        } else if (message.contains("спасибо") || message.contains("благодар")) {
            return "Всегда рады помочь! Обращайтесь! 😊";
        } else if (message.contains("привет") || message.contains("здравствуй") || message.contains("добрый")) {
            return "Здравствуйте! Рад вас слышать. Расскажите, чем могу помочь?";
        } else {
            return "Понял ваш вопрос. Можете описать проблему подробнее или приехать на диагностику? Мы найдем решение!";
        }
    }

    private void attachPhoto() {
        Toast.makeText(this, "Функция отправки фото скоро будет доступна", Toast.LENGTH_SHORT).show();
    }
}