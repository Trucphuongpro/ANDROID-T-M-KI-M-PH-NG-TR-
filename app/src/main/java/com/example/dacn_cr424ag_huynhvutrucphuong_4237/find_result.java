package com.example.dacn_cr424ag_huynhvutrucphuong_4237;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class find_result extends AppCompatActivity {
    ListView lvresult;
    ImageButton imgbtnReturn;
    MyArrayAdapter myadapter3;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_find_result);
        lvresult = findViewById(R.id.lvresult);
        imgbtnReturn = findViewById(R.id.imgbtnReturn);
        ArrayList<Room> searchResults = (ArrayList<Room>) getIntent().getSerializableExtra("search_results");
        lvresult = findViewById(R.id.lvresult);
        myadapter3 = new MyArrayAdapter(this, R.layout.canho, searchResults);
        lvresult.setAdapter(myadapter3);
        imgbtnReturn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        lvresult.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int i, long id) {
                Room a = searchResults.get(i);
                Intent intent = new Intent(find_result.this, info_activity.class);
                intent.putExtra("room_index", a );
                startActivity(intent);
            }
        });

    }
}