package com.example.mycarservice;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;

public class ReviewActivity extends AppCompatActivity {

    private RatingBar ratingBar;
    private EditText editReview;
    private Button btnSubmit;
    private RecyclerView recyclerReviews;
    private TextView textAverageRating;

    private List<Review> reviewList = new ArrayList<>();
    private ReviewAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_review);

        // Находим все View по правильным ID
        ratingBar = findViewById(R.id.ratingBar);
        editReview = findViewById(R.id.editReview);
        btnSubmit = findViewById(R.id.btnSubmitReview);
        recyclerReviews = findViewById(R.id.recyclerViewReviews);
        textAverageRating = findViewById(R.id.textAverageRating);

        // Настройка RecyclerView
        adapter = new ReviewAdapter(reviewList);
        recyclerReviews.setLayoutManager(new LinearLayoutManager(this));
        recyclerReviews.setAdapter(adapter);

        // Загрузка тестовых отзывов
        loadSampleReviews();
        updateAverageRating();

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                submitReview();
            }
        });
    }

    private void loadSampleReviews() {
        // Используем стандартные иконки вместо кастомных картинок
        reviewList.add(new Review("Иван Петров", 5.0f,
                "Отличный сервис! Быстро починили сцепление, качественно и недорого.",
                "15.12.2023", android.R.drawable.ic_menu_gallery));

        reviewList.add(new Review("Мария Сидорова", 4.5f,
                "Заменяли тормозные колодки. Все сделали быстро, но пришлось немного подождать.",
                "10.12.2023", 0));

        reviewList.add(new Review("Алексей Козлов", 5.0f,
                "Лучшие механики в городе! Диагностика показала реальную проблему, а не выдуманную.",
                "05.12.2023", android.R.drawable.ic_menu_camera));

        reviewList.add(new Review("Екатерина Волкова", 4.0f,
                "Хороший сервис, вежливый персонал. Цены адекватные.",
                "01.12.2023", 0));

        reviewList.add(new Review("Дмитрий Соколов", 5.0f,
                "Сделали полное ТО за разумные деньги. Буду рекомендовать друзьям!",
                "28.11.2023", android.R.drawable.ic_menu_gallery));
    }

    private void updateAverageRating() {
        if (reviewList.isEmpty()) {
            textAverageRating.setText("⭐ Пока нет отзывов");
            return;
        }

        float total = 0;
        for (Review review : reviewList) {
            total += review.getRating();
        }
        float average = total / reviewList.size();

        textAverageRating.setText(String.format("⭐ %.1f/5.0 • %d отзывов", average, reviewList.size()));
    }

    private void submitReview() {
        float rating = ratingBar.getRating();
        String text = editReview.getText().toString().trim();

        if (rating == 0) {
            Toast.makeText(this, "❌ Поставьте оценку", Toast.LENGTH_SHORT).show();
            return;
        }

        if (text.isEmpty()) {
            Toast.makeText(this, "❌ Напишите отзыв", Toast.LENGTH_SHORT).show();
            return;
        }

        // Добавляем новый отзыв
        Review newReview = new Review("Вы", rating, text, "Сегодня", 0);
        reviewList.add(0, newReview);
        adapter.notifyItemInserted(0);

        // Сбрасываем форму
        ratingBar.setRating(0);
        editReview.setText("");

        updateAverageRating();
        Toast.makeText(this, "✅ Отзыв добавлен!", Toast.LENGTH_SHORT).show();

        // Прокручиваем к новому отзыву
        recyclerReviews.scrollToPosition(0);
    }
}