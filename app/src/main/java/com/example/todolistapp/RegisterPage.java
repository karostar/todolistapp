package com.example.todolistapp;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class RegisterPage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportActionBar().hide();
        setContentView(R.layout.activity_register_page);
    }

    public void LoginScreen(View ww)
    {
        Intent gotoLoginScreen = new Intent(this,LoginPage.class);
        startActivity(gotoLoginScreen);
    }

    public void ClickRegister(View ww)
    {
        TextView email= (TextView) findViewById(R.id.edEmailRegister);
        TextView password= (TextView) findViewById(R.id.edPasswordRegister);
        TextView password2= (TextView) findViewById(R.id.edPassword2Register);

        if(email.getText().toString().equals(""))
            Toast.makeText(this, "Wprowadź adres email", Toast.LENGTH_LONG).show();
        else if(password.getText().toString().equals(""))
            Toast.makeText(this, "Wprowadź hasło", Toast.LENGTH_LONG).show();
        else if(password2.getText().toString().equals(""))
            Toast.makeText(this, "Powtórz hasło", Toast.LENGTH_LONG).show();

        else

        if(password.getText().toString().equals(password2.getText().toString()))
        {

                OkHttpClient client = new OkHttpClient();

                String url = "http://10.0.2.2/todoapp/SaveUser.php/?email="+email.getText()+"&password="+password.getText();

                Request request = new Request.Builder()
                        .url(url)
                        .build();

                client.newCall(request).enqueue(new Callback() {
                    @Override
                    public void onFailure(Call call, IOException e) {
                        e.printStackTrace();
                        Toast.makeText(RegisterPage.this, "fail", Toast.LENGTH_SHORT).show();
                    }

                    @Override
                    public void onResponse(Call call, Response response) throws IOException {
                        if (response.isSuccessful()) {
                            final String myResponse = response.body().string();

                            RegisterPage.this.runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                }
                            });
                        }
                    }
                });

            AlertDialog.Builder builder=new AlertDialog.Builder(this);
            builder.setMessage("Rejestracja zakończona pomyślnie")
                    .setPositiveButton("Zaloguj się", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {

                            LoginScreen(ww);
                        }
                    })
                    .setNegativeButton("Wyjdź", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            email.setText("");
                            password.setText("");
                            password2.setText("");

                        }
                    });
            builder.show();
        }
        else Toast.makeText(this, "Niezgodność haseł", Toast.LENGTH_LONG).show();
    }
}