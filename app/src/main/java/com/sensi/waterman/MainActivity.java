package com.sensi.waterman;


import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.*;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.sensi.waterman.utils.Constants;
import com.sensi.waterman.utils.SecurityUtils;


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
            String username = user.getText().toString().trim();
            String password = pw.getText().toString().trim();
            
            // Validate input
            if (TextUtils.isEmpty(username) || TextUtils.isEmpty(password)) {
                Toast.makeText(this, Constants.MSG_EMPTY_FIELDS, Toast.LENGTH_SHORT).show();
                return;
            }
            
            // Check for SQL injection attempts
            if (!SecurityUtils.isValidInput(username)) {
                Toast.makeText(this, "Invalid username format", Toast.LENGTH_SHORT).show();
                return;
            }
            
            if (db.checkUser(username, password)) {
                SharedPreferences sp = getSharedPreferences(Constants.PREFS_NAME, MODE_PRIVATE);
                SharedPreferences.Editor editor = sp.edit();
                editor.putString(Constants.PREF_USERNAME, username);
                editor.putString(Constants.PREF_ROLE, db.userRole(username, password));
                editor.putInt(Constants.PREF_USER_ID, db.getUserId(username, password));
                editor.apply();
                
                Toast.makeText(this, Constants.MSG_WELCOME_BACK + username, Toast.LENGTH_SHORT).show();
                intent = new Intent(MainActivity.this, HomeActivity.class);
                startActivity(intent);
                finish(); // Close login activity
            } else {
                Toast.makeText(this, Constants.MSG_INVALID_CREDENTIALS, Toast.LENGTH_SHORT).show();
            }
        });
        contact.setOnClickListener(view -> {
            cu.setAction(Intent.ACTION_VIEW);
            cu.setData(Uri.parse("https://wa.me/+212696791852?=I want to register in the app"));
            startActivity(cu);
        });
    }
}