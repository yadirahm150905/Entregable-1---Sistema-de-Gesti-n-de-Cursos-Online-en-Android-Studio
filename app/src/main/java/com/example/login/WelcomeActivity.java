package com.example.login;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {
    private TextView tvWelcome;
    private Button btnVerCursos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        tvWelcome = findViewById(R.id.tvWelcome);
        btnVerCursos = findViewById(R.id.btnVerCursos);

        String userName = getIntent().getStringExtra("USER_NAME");
        tvWelcome.setText("Bienvenido, " + userName + "!");

        btnVerCursos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(WelcomeActivity.this, CoursesListActivity.class);
                startActivity(intent);
            }
        });
    }
}