package com.example.thuvien;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CardActivity extends AppCompatActivity {
    private EditText edtMaThe, edtMSSV, edtHoTen, edtEmail, edtSoDienThoai, edtLop, edtKhoa;
    private RecyclerView recyclerView;
    private AccountQueryDB db;
    private CardAdapter adapter;
    private List<TheThuVien> list;
    private Button btnLuu;
    private boolean isEditMode = false;
    private String currentMaThe;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_card);

        db = new AccountQueryDB(this);
        list = db.getAllAccounts();

        initViews();
        setupRecycler();

        btnLuu.setOnClickListener(v -> {
            TheThuVien the = new TheThuVien(
                    edtMaThe.getText().toString(),
                    edtMSSV.getText().toString(),
                    edtHoTen.getText().toString(),
                    edtEmail.getText().toString(),
                    edtSoDienThoai.getText().toString(),
                    edtLop.getText().toString(),
                    edtKhoa.getText().toString(),
                    "Hoạt động"
            );

            if (isEditMode) {
                db.updateAccount(the);
                Toast.makeText(this, "Cập nhật thành công", Toast.LENGTH_SHORT).show();
                isEditMode = false;
            } else {
                db.addAccount(the);
                Toast.makeText(this, "Thêm mới thành công", Toast.LENGTH_SHORT).show();
            }

            clearFields();
            reloadData();
        });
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
            }

            @Override
            public void onLock(TheThuVien account) {
                db.disableAccount(account.getMaThe());
                Toast.makeText(CardActivity.this, "Đã khóa thẻ " + account.getMaThe(), Toast.LENGTH_SHORT).show();
                reloadData();
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }

    private void reloadData() {
        list = db.getAllAccounts();
        adapter.setList(list);
    }

    private void clearFields() {
        edtMaThe.setText("");
        edtMSSV.setText("");
        edtHoTen.setText("");
        edtEmail.setText("");
        edtSoDienThoai.setText("");
        edtLop.setText("");
        edtKhoa.setText("");
    }
}
