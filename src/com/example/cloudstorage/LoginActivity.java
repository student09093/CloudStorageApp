package com.example.cloudstorage;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

public class LoginActivity extends Activity {
    
    private EditText etUsername, etEmail, etPassword;
    private Button btnAction;
    private TextView tvToggleMode;
    private ProgressBar progressBar;
    private LinearLayout layoutUsername;
    private boolean isLoginMode = true;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        
        // Инициализация элементов интерфейса
        initViews();
        
        // Настройка слушателей
        setupListeners();
        
        // Установка начального режима
        updateUIMode();
    }
    
    /**
     * Инициализация элементов интерфейса
     */
    private void initViews() {
        layoutUsername = (LinearLayout) findViewById(R.id.layout_username);
        etUsername = (EditText) findViewById(R.id.et_username);
        etEmail = (EditText) findViewById(R.id.et_email);
        etPassword = (EditText) findViewById(R.id.et_password);
        btnAction = (Button) findViewById(R.id.btn_action);
        tvToggleMode = (TextView) findViewById(R.id.tv_toggle_mode);
        progressBar = (ProgressBar) findViewById(R.id.progress_bar);
    }
    
    /**
     * Настройка слушателей событий
     */
    private void setupListeners() {
        btnAction.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isLoginMode) {
                    performLogin();
                } else {
                    performRegister();
                }
            }
        });
        
        tvToggleMode.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                isLoginMode = !isLoginMode;
                updateUIMode();
            }
        });
    }
    
    /**
     * Обновление интерфейса в зависимости от режима
     */
    private void updateUIMode() {
        if (isLoginMode) {
            // Режим входа
            layoutUsername.setVisibility(View.GONE);
            btnAction.setText("Войти");
            tvToggleMode.setText("Нет аккаунта? Зарегистрируйтесь");
        } else {
            // Режим регистрации
            layoutUsername.setVisibility(View.VISIBLE);
            btnAction.setText("Зарегистрироваться");
            tvToggleMode.setText("Уже есть аккаунт? Войдите");
        }
    }
    
    /**
     * Выполнение входа
     */
    private void performLogin() {
        final String email = etEmail.getText().toString().trim();
        final String password = etPassword.getText().toString().trim();
        
        // Проверка на пустые поля
        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // Показываем прогресс
        showProgress(true);
        
        // Имитация запроса к серверу
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Скрываем прогресс
                showProgress(false);
                
                // Создаем пользователя
                String username = "user_" + email.split("@")[0];
                User user = new User(username, email);
                user.setToken("demo_token_123");
                
                // Сохраняем данные
                saveUserData(user);
                
                // Переходим к списку файлов
                navigateToFileList(user);
            }
        }, 1500);
    }
    
    /**
     * Выполнение регистрации
     */
    private void performRegister() {
        final String username = etUsername.getText().toString().trim();
        final String email = etEmail.getText().toString().trim();
        final String password = etPassword.getText().toString().trim();
        
        // Проверка на пустые поля
        if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // Проверка длины пароля
        if (password.length() < 6) {
            Toast.makeText(this, "Пароль должен быть не менее 6 символов", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // Показываем прогресс
        showProgress(true);
        
        // Имитация запроса к серверу
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Скрываем прогресс
                showProgress(false);
                
                // Создаем пользователя
                User user = new User(username, email);
                user.setToken("demo_token_123");
                
                // Сохраняем данные
                saveUserData(user);
                
                // Переходим к списку файлов
                navigateToFileList(user);
            }
        }, 1500);
    }
    
    /**
     * Сохранение данных пользователя
     */
    private void saveUserData(User user) {
        SharedPreferences prefs = getSharedPreferences("cloud_prefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putBoolean("is_logged_in", true);
        editor.putString("username", user.getUsername());
        editor.putString("email", user.getEmail());
        editor.putString("token", user.getToken());
        editor.apply();
    }
    
    /**
     * Переход к списку файлов
     */
    private void navigateToFileList(User user) {
        Intent intent = new Intent(LoginActivity.this, FileListActivity.class);
        intent.putExtra("user", user);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
    
    /**
     * Отображение/скрытие прогресс-бара
     */
    private void showProgress(boolean show) {
        progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
        btnAction.setEnabled(!show);
        tvToggleMode.setEnabled(!show);
    }
}