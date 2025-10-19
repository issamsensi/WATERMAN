package com.sensi.waterman;


import android.content.Intent;
import android.content.SharedPreferences;

import android.net.Uri;

import android.os.Bundle;

import android.widget.*;
import android.widget.EditText;

import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {
    private EditText user;
    private EditText pw;
    private Intent cu = new Intent();
    private Intent intent = new Intent();
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);

        // bach maybanch toolbar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        // variables
        TextView login = findViewById(R.id.button);
        TextView contact = findViewById(R.id.yesno);
        user = findViewById(R.id.edittext1);
        pw = findViewById(R.id.edittext3);
        db = new DatabaseHelper(this);

        login.setOnClickListener(view -> {
            String username = user.getText().toString();
            String password = pw.getText().toString();
            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter username and password", Toast.LENGTH_SHORT).show();
                return;
            }
            if (db.checkUser(username, password)) {
                SharedPreferences sp = getSharedPreferences("my_prefs", MODE_PRIVATE);
                SharedPreferences.Editor editor = sp.edit();
                editor.putString("username", username);
                editor.putString("role",db.userRole(username,password));
                editor.putInt("user_id",db.getUserId(username,password));
                editor.apply();
                Toast.makeText(this, "welcome back " + username, Toast.LENGTH_SHORT).show();
                intent = new Intent(MainActivity.this, HomeActivity.class);
                startActivity(intent);
            }else{
                Toast.makeText(this, "Invalid username or password", Toast.LENGTH_SHORT).show();
            }

        });
        contact.setOnClickListener(view -> {
            cu.setAction(Intent.ACTION_VIEW);
            cu.setData(Uri.parse("https://wa.me/+212696791852?=I want to register in the app"));
            startActivity(cu);
        });
    }
}