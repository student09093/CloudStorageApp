package com.example.cloudstorage;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;

public class MainActivity extends Activity {
    private static final String TAG = "MainActivity";
    private static final int SPLASH_DURATION = 2000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "Запуск главной активности");
        
        setContentView(R.layout.activity_main);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                checkLoginStatus();
            }
        }, SPLASH_DURATION);
    }

    private void checkLoginStatus() {
        Log.d(TAG, "Проверка статуса авторизации");

        SharedPreferences prefs = getSharedPreferences("cloud_prefs", MODE_PRIVATE);
        boolean isLoggedIn = prefs.getBoolean("is_logged_in", false);
        String username = prefs.getString("username", "");
        
        Intent intent;
        if (isLoggedIn && !username.isEmpty()) {
            Log.i(TAG, "Пользователь уже авторизован: " + username);
            User user = new User(username, prefs.getString("email", ""));
            user.setToken(prefs.getString("token", ""));
            
            intent = new Intent(MainActivity.this, FileListActivity.class);
            intent.putExtra("user", user);
        } else {
            Log.i(TAG, "Требуется авторизация");
            intent = new Intent(MainActivity.this, LoginActivity.class);
        }
        
        startActivity(intent);
        finish();
    }
}