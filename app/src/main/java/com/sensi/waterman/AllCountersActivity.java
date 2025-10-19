package com.sensi.waterman;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AllCountersActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private CounterAdapter adapter;
    private List<Counter> counterList;
    private DatabaseHelper db;
    private ImageView back;
    private Intent backhome = new Intent();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.all_counters);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        getWindow().setStatusBarColor(this.getResources().getColor(R.color.colorPrimary));

        recyclerView = findViewById(R.id.recyclerview1);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        db = new DatabaseHelper(this);
        counterList = db.getAllCounters();

        adapter = new CounterAdapter(this, counterList);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        back = findViewById(R.id.back);
        back.setOnClickListener(view->{
            backhome = new Intent(AllCountersActivity.this, HomeActivity.class);
            startActivity(backhome);
        });


    }
}
