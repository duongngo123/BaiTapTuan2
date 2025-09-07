package com.example.baitaptuan2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvMain;
    private Button btnClick;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ view
        tvMain = findViewById(R.id.tvMain);
        btnClick = findViewById(R.id.btnClick);

        // Xử lý sự kiện nút bấm
        btnClick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tvMain.setText("Bạn vừa nhấn nút! Ứng dụng chạy thành công 🎉");
            }
        });
    }
}