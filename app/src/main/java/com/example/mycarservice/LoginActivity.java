package com.example.mycarservice;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class LoginActivity extends AppCompatActivity {

    private EditText usernameInput, passwordInput;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        databaseHelper = new DatabaseHelper(this);

        usernameInput = findViewById(R.id.edit_username);
        passwordInput = findViewById(R.id.edit_password);
        Button loginBtn = findViewById(R.id.btn_login);
        TextView registerLink = findViewById(R.id.text_register_link);

        // Обработчик кнопки входа
        loginBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                loginUser();
            }
        });

        // Обработчик кнопки регистрации - ТЕПЕРЬ РАБОЧИЙ!
        registerLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Просто открываем активность регистрации
                Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
                startActivity(intent);
            }
        });
    }

    private void loginUser() {
        String username = usernameInput.getText().toString();
        String password = passwordInput.getText().toString();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "❌ Заполните все поля", Toast.LENGTH_SHORT).show();
            return;
        }

        // Проверяем пользователя в базе данных
        User user = databaseHelper.checkUser(username, password);

        if (user != null) {
            Toast.makeText(this, "✅ Успешный вход!", Toast.LENGTH_SHORT).show();

            if ("mechanic".equals(user.getUserType())) {
                startActivity(new Intent(LoginActivity.this, MainActivity.class));
            } else {
                startActivity(new Intent(LoginActivity.this, ClientActivity.class));
            }
            finish();
        } else {
            Toast.makeText(this, "❌ Неверный логин или пароль", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onDestroy() {
        if (databaseHelper != null) {
            databaseHelper.close();
        }
        super.onDestroy();
    }
}