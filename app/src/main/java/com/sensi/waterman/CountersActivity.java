package com.sensi.waterman;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CountersActivity extends AppCompatActivity {

    private EditText locationEditText, ownerEditText, numberEditText;
    private ImageView backButton;
    private View addCounterButton;
    private RecyclerView countersRecyclerView;
    private AdminCounterAdapter counterAdapter;
    private DatabaseHelper db;
    private List<Counter> countersList;
    Intent intent = new Intent();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.counters);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        db = new DatabaseHelper(this);
        initializeViews();
        setupRecyclerView();
        loadCounters();
        setupEventListeners();
    }

    private void initializeViews() {
        locationEditText = findViewById(R.id.location);
        ownerEditText = findViewById(R.id.owner);
        numberEditText = findViewById(R.id.number);
        backButton = findViewById(R.id.back);
        addCounterButton = findViewById(R.id.add_counter);
        countersRecyclerView = findViewById(R.id.recyclerview1);
    }

    private void setupRecyclerView() {
        countersRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        counterAdapter = new AdminCounterAdapter(this, countersList, db);
        countersRecyclerView.setAdapter(counterAdapter);
    }

    private void loadCounters() {
        countersList = db.getAllCounters();
        counterAdapter = new AdminCounterAdapter(this, countersList, db);
        countersRecyclerView.setAdapter(counterAdapter);
    }

    private void setupEventListeners() {
        backButton.setOnClickListener(v -> {
            intent = new Intent(CountersActivity.this, HomeActivity.class);
            startActivity(intent);
        });

        addCounterButton.setOnClickListener(v -> addNewCounter());
    }

    private void addNewCounter() {
        String location = locationEditText.getText().toString().trim();
        String owner = ownerEditText.getText().toString().trim();
        String number = numberEditText.getText().toString().trim();

        if (location.isEmpty() || owner.isEmpty() || number.isEmpty()) {
            Toast.makeText(this, "الرجاء إدخال جميع البيانات", Toast.LENGTH_SHORT).show();
            return;
        }

        if (db.addCounter(number, owner, location)) {
            Toast.makeText(this, "تم إضافة العداد بنجاح", Toast.LENGTH_SHORT).show();
            loadCounters();
            clearInputFields();
        } else {
            Toast.makeText(this, "فشل في إضافة العداد", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearInputFields() {
        locationEditText.setText("");
        ownerEditText.setText("");
        numberEditText.setText("");
        locationEditText.requestFocus();
    }
}