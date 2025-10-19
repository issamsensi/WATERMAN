package com.sensi.waterman;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.sensi.waterman.DatabaseHelper;
import com.sensi.waterman.User;
import com.sensi.waterman.UserAdapter;

import java.util.List;

public class UsersActivity extends AppCompatActivity {

    Spinner roleSpinner;
    TextView addUser, user, pwd;
    RecyclerView recyclerView;
    UserAdapter adapter;
    DatabaseHelper db;
    List<User> users;
    ImageView back;
    Intent intent = new Intent();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.users);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        db = new DatabaseHelper(this);

        roleSpinner = findViewById(R.id.roleSpinner);
        user = findViewById(R.id.user);
        pwd = findViewById(R.id.password);
        addUser = findViewById(R.id.add_user);
        recyclerView = findViewById(R.id.recyclerview1);
        back = findViewById(R.id.back);

        String[] roles = {"user", "admin"};
        ArrayAdapter<String> adapterRole = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, roles);
        adapterRole.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        roleSpinner.setAdapter(adapterRole);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        loadUsers();
        back.setOnClickListener(v -> {
            intent = new Intent(UsersActivity.this, HomeActivity.class);
            startActivity(intent);
        });

        addUser.setOnClickListener(view -> {
            String username = user.getText().toString().trim();
            String password = pwd.getText().toString().trim();
            String role = roleSpinner.getSelectedItem().toString();

            if (db.addUser(username, password, role)) {
                Toast.makeText(this, "تم إضافة المستخدم بنجاح", Toast.LENGTH_SHORT).show();
                loadUsers();
                user.setText("");
                pwd.setText("");
            } else {
                Toast.makeText(this, "فشل في الإضافة", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadUsers() {
        users = db.getAllUsers();
        adapter = new UserAdapter(this, users, db);
        recyclerView.setAdapter(adapter);
    }
}
