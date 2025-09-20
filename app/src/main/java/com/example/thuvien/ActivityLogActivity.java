package com.example.thuvien;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ActivityLogActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    ActivityLogAdapter adapter;
    List<ActivityLog> logs;
    MyQueryDB db;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_log_list);

        recyclerView = findViewById(R.id.recyclerLog);
        db = new MyQueryDB(this);
        logs = db.getAllActivityLogs();

        adapter = new ActivityLogAdapter(logs);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }
}
