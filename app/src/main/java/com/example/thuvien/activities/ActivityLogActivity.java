package com.example.thuvien.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thuvien.adapters.ActivityLogAdapter;
import com.example.thuvien.services.LibraryServiceFacade;
import com.example.thuvien.R;
import com.example.thuvien.session.SessionManager;
import com.example.thuvien.models.ActivityLog;

import java.util.ArrayList;
import java.util.List;

public class ActivityLogActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private ActivityLogAdapter adapter;
    private final List<ActivityLog> logs = new ArrayList<>();
    private LibraryServiceFacade libraryFacade;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        if (!SessionManager.requireAdmin(this)) {
            return;
        }
        setContentView(R.layout.activity_log_list);

        recyclerView = findViewById(R.id.recyclerLog);
        libraryFacade = LibraryServiceFacade.createDefault(this);

        adapter = new ActivityLogAdapter(logs);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
        reloadLogs();
    }

    @Override
    protected void onResume() {
        super.onResume();
        reloadLogs();
    }

    private void reloadLogs() {
        logs.clear();
        logs.addAll(libraryFacade.getAllActivityLogs());
        adapter.notifyDataSetChanged();
    }
}
