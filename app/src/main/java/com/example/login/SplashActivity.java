package com.example.login;

import android.content.Intent;

import android.os.Bundle;

import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;



public class SplashActivity extends AppCompatActivity {



    @Override

    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_splash);



        // Duración del splash en milisegundos (2 segundos)

        int splashDuration = 2000;



        new Handler().postDelayed(new Runnable() {

            @Override

            public void run() {

                // Navega a la actividad principal

                Intent intent = new Intent(SplashActivity.this, MainActivity.class);

                startActivity(intent);

                finish(); // Finaliza la actividad del splash para que no vuelva al presionar "Atrás"

            }

        }, splashDuration);

    }

}
