package com.example.cloudstorage;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class FileListActivity extends Activity {
    
    private ListView listView;
    private ArrayAdapter<String> adapter;
    private ProgressBar progressBar;
    private TextView tvEmpty;
    private TextView tvTitle;
    private TextView tvCurrentPath;
    private ImageButton btnLogout;
    
    private List<String> fileNames = new ArrayList<String>();
    private User currentUser;
    private String currentPath = "/";
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_file_list);
        
        currentUser = (User) getIntent().getSerializableExtra("user");
        if (currentUser == null) {
            finish();
            return;
        }
        
        initViews();
        loadFiles();
    }
    
    private void initViews() {
        tvTitle = (TextView) findViewById(R.id.tv_title);
        tvCurrentPath = (TextView) findViewById(R.id.tv_current_path);
        btnLogout = (ImageButton) findViewById(R.id.btn_logout);
        listView = (ListView) findViewById(R.id.list_view);
        progressBar = (ProgressBar) findViewById(R.id.progress_bar);
        tvEmpty = (TextView) findViewById(R.id.tv_empty);
        
        tvTitle.setText("Облачное хранилище");
        updatePathDisplay();
        
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logout();
            }
        });
        
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String fileName = fileNames.get(position);
                Toast.makeText(FileListActivity.this, "Выбрано: " + fileName, Toast.LENGTH_SHORT).show();
            }
        });
    }
    
    private void updatePathDisplay() {
        tvCurrentPath.setText("Текущий путь: " + currentPath);
    }
    
    private void loadFiles() {
        showLoading(true);
        
        // Имитация загрузки с сервера
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                fileNames.clear();
                
                // Добавляем тестовые файлы в зависимости от пути
                if (currentPath.equals("/")) {
                    fileNames.add("📁 Документы");
                    fileNames.add("📁 Фото");
                    fileNames.add("📁 Музыка");
                    fileNames.add("📄 отчет.pdf");
                    fileNames.add("🖼 фото.jpg");
                    fileNames.add("🎵 музыка.mp3");
                } else if (currentPath.equals("/documents")) {
                    fileNames.add("📄 работа.docx");
                    fileNames.add("📄 отчет.pdf");
                    fileNames.add("📄 список.txt");
                } else if (currentPath.equals("/photos")) {
                    fileNames.add("🖼 отпуск.jpg");
                    fileNames.add("🖼 семья.png");
                    fileNames.add("🖼 закат.gif");
                } else if (currentPath.equals("/music")) {
                    fileNames.add("🎵 песня1.mp3");
                    fileNames.add("🎵 песня2.mp3");
                    fileNames.add("🎵 альбом.zip");
                }
                
                adapter = new ArrayAdapter<String>(FileListActivity.this, 
                        android.R.layout.simple_list_item_1, fileNames);
                listView.setAdapter(adapter);
                
                showLoading(false);
                updateEmptyState();
            }
        }, 1000);
    }
    
    private void updateEmptyState() {
        if (fileNames.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            listView.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            listView.setVisibility(View.VISIBLE);
        }
    }
    
    private void showLoading(boolean show) {
        progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
        listView.setVisibility(show ? View.GONE : View.VISIBLE);
    }
    
    private void logout() {
        SharedPreferences prefs = getSharedPreferences("cloud_prefs", MODE_PRIVATE);
        prefs.edit().clear().apply();
        
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
    
    @Override
    public void onBackPressed() {
        if (!currentPath.equals("/")) {
            // Возвращаемся в родительскую папку
            int lastSlash = currentPath.lastIndexOf('/');
            if (lastSlash > 0) {
                currentPath = currentPath.substring(0, lastSlash);
            } else {
                currentPath = "/";
            }
            updatePathDisplay();
            loadFiles();
        } else {
            super.onBackPressed();
        }
    }
}