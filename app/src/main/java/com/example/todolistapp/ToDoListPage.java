package com.example.todolistapp;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class ToDoListPage extends AppCompatActivity {

    private AlertDialog.Builder dialogBuilder;
    private AlertDialog dialog;
    private EditText newTask;
    private Button save, cancel;
    int userId;
    ListView listView;
    EditText editText;

    ArrayList<Task> arrayList=new ArrayList<>();
    ListAdapter listAdapter = new ListAdapter(this,arrayList);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportActionBar().hide();
        setContentView(R.layout.activity_to_do_list_page);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            userId = extras.getInt("id");
        }

        //listView=findViewById(R.id.idList);

        //listView.setAdapter(listAdapter);
        //getList(arrayList,listAdapter);

        Button button=(Button) findViewById(R.id.addTask);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                createNewDialog();
            }
        });


    }


    public void createNewDialog()
    {
        dialogBuilder=new AlertDialog.Builder(this);
        final View popupView=getLayoutInflater().inflate(R.layout.popup,null);

        dialogBuilder.setView(popupView);

        newTask=(EditText) popupView.findViewById(R.id.addTask);
        save=(Button) popupView.findViewById(R.id.btnSave);
        cancel=(Button) popupView.findViewById(R.id.btnCancel);

        dialog=dialogBuilder.create();
        dialog.show();

        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ToDoListPage.this, "Zapisano zmiany", Toast.LENGTH_LONG).show();
                dialog.dismiss();
            }
        });

        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
    }

    public void getList(ArrayList<Task> arrayList, ListAdapter listAdapter)
    {
        OkHttpClient client = new OkHttpClient();

        String url = "http://10.0.2.2/todoapp/GetTasks.php/?userId="+userId;

        Request request = new Request.Builder()
                .url(url)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                e.printStackTrace();
                Toast.makeText(ToDoListPage.this, "fail", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    final String myResponse = response.body().string();

                    ToDoListPage.this.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            try {
                                JSONArray jsonArray = new JSONArray(myResponse);

                                if (jsonArray != null && jsonArray.length() > 0) {

                                        for (int i=0;i<jsonArray.length();i++){
                                            JSONObject jsonObject = jsonArray.getJSONObject(i);
                                            Task task=new Task(Integer.parseInt(jsonObject.getString("userId")),
                                                    jsonObject.getString("task"),jsonObject.getString("category"),jsonObject.getString("deadlineDate"));
                                            arrayList.add(task);
                                        }
                                    }
                                    listAdapter.notifyDataSetChanged();


                            } catch (JSONException e) {
                                e.printStackTrace();
                            }

                        }
                    });
                }
                }
            });

    }

    public void addTask(View ww)
    {
        //editText= (EditText)findViewById(R.id.edNewTask);
        OkHttpClient client = new OkHttpClient();

        String url = "http://10.0.2.2/todoapp/SaveTask.php/?userId="+userId+"&task="+editText.getText();

        Request request = new Request.Builder()
                .url(url)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                e.printStackTrace();
                Toast.makeText(ToDoListPage.this, "fail", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    final String myResponse = response.body().string();

                    ToDoListPage.this.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            //Task task=new Task(userId,editText.getText().toString(),spinner, data)''
                            //arrayList.add(task);
                            listAdapter.notifyDataSetChanged();
                            editText.setText("");


                        }
                    });
                }
            }
        });

    }

    public void deleteTask(View ww)
    {
        OkHttpClient client = new OkHttpClient();

        String url = "http://10.0.2.2/todoapp/DeleteTask.php/?userId="+userId+"&task=";//+arrayList.get(position);
        //arrayList.remove(position);

        Request request = new Request.Builder()
                .url(url)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                e.printStackTrace();
                Toast.makeText(ToDoListPage.this, "fail", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    final String myResponse = response.body().string();

                    ToDoListPage.this.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {

                        }
                    });
                }
            }
        });
        listAdapter.notifyDataSetChanged();
    }
}