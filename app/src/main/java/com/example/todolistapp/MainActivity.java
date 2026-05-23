package com.example.todolistapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportActionBar().hide();
        setContentView(R.layout.activity_main);
    }

    public void LoginScreen(View ww)
    {
        Intent gotoLoginScreen = new Intent(this,LoginPage.class);
        startActivity(gotoLoginScreen);
    }

    public void RegisterScreen(View ww)
    {
        Intent gotoRegisterScreen = new Intent(this,RegisterPage.class);
        startActivity(gotoRegisterScreen);
    }
}