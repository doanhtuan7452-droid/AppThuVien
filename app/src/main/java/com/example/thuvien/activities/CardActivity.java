package com.example.thuvien.activities;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thuvien.adapters.CardAdapter;
import com.example.thuvien.services.LibraryServiceFacade;
import com.example.thuvien.R;
import com.example.thuvien.session.SessionManager;
import com.example.thuvien.models.TheThuVien;

import java.util.ArrayList;
import java.util.List;

public class CardActivity extends AppCompatActivity {
    private EditText edtMaThe;
    private EditText edtMSSV;
    private EditText edtHoTen;
    private EditText edtEmail;
    private EditText edtSoDienThoai;
    private EditText edtLop;
    private EditText edtKhoa;
    private RecyclerView recyclerView;
    private LibraryServiceFacade libraryFacade;
    private CardAdapter adapter;
    private final List<TheThuVien> list = new ArrayList<>();
    private Button btnLuu;
    private boolean isEditMode = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!SessionManager.requireAdmin(this)) {
            return;
        }
        setContentView(R.layout.activity_card);

        libraryFacade = LibraryServiceFacade.createDefault(this);
        list.addAll(libraryFacade.getAllAccounts());

        initViews();
        setupRecycler();

        btnLuu.setOnClickListener(v -> saveCard());
    }

    private void saveCard() {
        String maThe = edtMaThe.getText().toString().trim();
        String mssv = edtMSSV.getText().toString().trim();
        String hoTen = edtHoTen.getText().toString().trim();
        String email = edtEmail.getText().toString().trim();
        String soDienThoai = edtSoDienThoai.getText().toString().trim();
        String lop = edtLop.getText().toString().trim();
        String khoa = edtKhoa.getText().toString().trim();

        if (maThe.isEmpty() || mssv.isEmpty() || hoTen.isEmpty()) {
            Toast.makeText(this, "Ma the, MSSV va ho ten la bat buoc", Toast.LENGTH_SHORT).show();
            return;
        }
        if (!email.isEmpty() && !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Email khong hop le", Toast.LENGTH_SHORT).show();
            return;
        }

        TheThuVien the = new TheThuVien(maThe, mssv, hoTen, email, soDienThoai, lop, khoa, "Ho\u1ea1t \u0111\u1ed9ng");

        boolean success;
        if (isEditMode) {
            success = libraryFacade.updateAccount(the);
            if (success) {
                Toast.makeText(this, "Cap nhat thanh cong", Toast.LENGTH_SHORT).show();
            }
        } else {
            success = libraryFacade.addAccount(the);
            if (success) {
                Toast.makeText(this, "Them moi thanh cong", Toast.LENGTH_SHORT).show();
            }
        }

        if (!success) {
            Toast.makeText(this, "Luu that bai. Co the ma the/MSSV da ton tai", Toast.LENGTH_LONG).show();
            return;
        }

        clearFields();
        reloadData();
    }

    private void initViews() {
        edtMaThe = findViewById(R.id.edtMaThe);
        edtMSSV = findViewById(R.id.edtMSSV);
        edtHoTen = findViewById(R.id.edtHoTen);
        edtEmail = findViewById(R.id.edtEmail);
        edtSoDienThoai = findViewById(R.id.edtSoDienThoai);
        edtLop = findViewById(R.id.edtLop);
        edtKhoa = findViewById(R.id.edtKhoa);
        btnLuu = findViewById(R.id.btnLuuThe);
        recyclerView = findViewById(R.id.recyclerTheThuVien);
    }

    private void setupRecycler() {
        adapter = new CardAdapter(this, list, new CardAdapter.OnItemActionListener() {
            @Override
            public void onEdit(TheThuVien account) {
                isEditMode = true;
                edtMaThe.setText(account.getMaThe());
                edtMSSV.setText(account.getMssv());
                edtHoTen.setText(account.getHoTen());
                edtEmail.setText(account.getEmail());
                edtSoDienThoai.setText(account.getSoDienThoai());
                edtLop.setText(account.getLop());
                edtKhoa.setText(account.getKhoa());
                edtMaThe.setEnabled(false);
                edtMSSV.setEnabled(false);
                btnLuu.setText("Cap nhat");
            }

            @Override
            public void onLock(TheThuVien account) {
                boolean success = libraryFacade.disableAccount(account.getMaThe());
                if (success) {
                    Toast.makeText(CardActivity.this, "Da khoa the " + account.getMaThe(), Toast.LENGTH_SHORT).show();
                    reloadData();
                } else {
                    Toast.makeText(CardActivity.this, "Khong the khoa the", Toast.LENGTH_SHORT).show();
                }
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }

    private void reloadData() {
        list.clear();
        list.addAll(libraryFacade.getAllAccounts());
        adapter.notifyDataSetChanged();
    }

    private void clearFields() {
        isEditMode = false;
        edtMaThe.setEnabled(true);
        edtMSSV.setEnabled(true);
        edtMaThe.setText("");
        edtMSSV.setText("");
        edtHoTen.setText("");
        edtEmail.setText("");
        edtSoDienThoai.setText("");
        edtLop.setText("");
        edtKhoa.setText("");
        btnLuu.setText("Luu");
    }
}
