package com.example.todolistapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class LoginPage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportActionBar().hide();
        setContentView(R.layout.activity_login_page);
    }

    public void RegisterScreen(View ww)
    {
        Intent gotoRegisterScreen = new Intent(this,RegisterPage.class);
        startActivity(gotoRegisterScreen);
    }

    public void ClickLogin(View ww)
    {
        TextView email= (TextView) findViewById(R.id.edEmailLogin);
        TextView password= (TextView) findViewById(R.id.edPasswordLogin);

        //Intent correctLogin = new Intent(this,ToDoListPage.class);
        //startActivity(correctLogin);


        OkHttpClient client = new OkHttpClient();

        String url = "http://10.0.2.2/todoapp/GetUser.php/?email="+email.getText()+"&password="+password.getText();

        Request request = new Request.Builder()
                .url(url)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                e.printStackTrace();
                Toast.makeText(LoginPage.this, "fail", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    final String myResponse = response.body().string();

                    LoginPage.this.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            try {
                                JSONArray jsonArray = new JSONArray(myResponse);

                                if(jsonArray!=null && jsonArray.length()>0) {
                                    JSONObject jsonObject = new JSONObject(jsonArray.getJSONObject(0) + "");
                                    String userIdString = jsonObject.getString("userId");
                                    int userId=Integer.parseInt(userIdString);
                                    Intent correctLogin = new Intent(LoginPage.this,ToDoListPage.class);
                                    correctLogin.putExtra("id",userId);
                                    startActivity(correctLogin);
                                }
                                else
                                    Toast.makeText(LoginPage.this, "Błędny email lub hasło", Toast.LENGTH_SHORT).show();


                            } catch (JSONException e) {
                                e.printStackTrace();
                            }

                        }
                    });
                }
            }
        });
        //jesli nie ma to wpisuje błędne hasło lub login
    }
}