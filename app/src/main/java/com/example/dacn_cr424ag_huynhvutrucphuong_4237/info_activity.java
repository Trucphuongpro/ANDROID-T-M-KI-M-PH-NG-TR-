package com.example.dacn_cr424ag_huynhvutrucphuong_4237;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.squareup.picasso.Picasso;

public class info_activity extends AppCompatActivity {
    ImageView imgRoom;
    ImageButton imgbtn_Return, imgbtnCall, imgbtnSMS;
    TextView txt_loai, txt_diachi, txt_sdt, txt_trangthai, txt_gia;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info);
        imgRoom = findViewById(R.id.imgRoom);
        txt_diachi = findViewById(R.id.txt_diachi);
        txt_sdt = findViewById(R.id.txt_sdt);
        txt_loai = findViewById(R.id.txt_loai);
        txt_trangthai = findViewById(R.id.txt_trangthai);
        imgbtn_Return = findViewById(R.id.imgbtn_Return);
        imgbtnCall = findViewById(R.id.imgbtnCall);
        txt_gia = findViewById(R.id.txt_gia);
        imgbtnSMS = findViewById(R.id.imgbtnSMS);
        Room selectedRoom = (Room) getIntent().getSerializableExtra("room_index");
        Uri imageUri = Uri.parse(selectedRoom.getImageRoom());
        Picasso.with(info_activity.this).load(imageUri)
                .error(R.drawable.bcd)
                .into(imgRoom);
        txt_diachi.setText("Địa chỉ: "+ selectedRoom.getDiaChi());
        txt_sdt.setText("Số điện thoại: " + selectedRoom.getSdt());
        txt_loai.setText("Loại: " +  selectedRoom.getLoai());
        txt_trangthai.setText("Trạng thái: " + selectedRoom.getTrangThai());
        txt_gia.setText("Giá: " +  selectedRoom.getGia());
        imgbtn_Return.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        imgbtnCall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent callintent = new Intent(Intent.ACTION_CALL, Uri.parse("tel:" + selectedRoom.getSdt().toString()));
                if (ActivityCompat.checkSelfPermission(info_activity.this, android.Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(info_activity.this, new String[]{android.Manifest.permission.CALL_PHONE},1);
                    return;
                }
                startActivity(callintent);
            }
        });

        imgbtnSMS.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent smsintent = new Intent(Intent.ACTION_SENDTO, Uri.parse("smsto::" + selectedRoom.getSdt().toString()));
                startActivity(smsintent);
            }
        });

    }
}