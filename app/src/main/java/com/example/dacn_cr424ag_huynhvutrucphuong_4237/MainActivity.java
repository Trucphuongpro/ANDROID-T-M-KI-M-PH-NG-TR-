package com.example.dacn_cr424ag_huynhvutrucphuong_4237;

import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.TabHost;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    EditText edtSearch;
    ImageButton imgbtnSearch;
    TabHost mytab;
    ListView lv, lv2;
    ArrayList<Room> mylist, mylist2;
    MyArrayAdapter myadapter, myadapter2;

    String DB_PATH_SUFFIX = "/databases/";
    SQLiteDatabase database = null;
    String DATABASE_NAME = "qlphong.db";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        anhxa();
        addControl();
    }

    private void anhxa() {
        lv2 = findViewById(R.id.lv2);
        lv = findViewById(R.id.lv1);
        edtSearch = findViewById(R.id.edtSearch);
        imgbtnSearch = findViewById(R.id.imgbtnSearch);
        mytab = findViewById(R.id.mytab);
    }

    private void addControl() {
        mylist2 = new ArrayList<>();
        mylist = new ArrayList<>();

        database = openOrCreateDatabase("qlphong.db", MODE_ENABLE_WRITE_AHEAD_LOGGING, null);
        processCopy();

        if (database != null && database.isOpen()) {
            database.close();
        }

        this.deleteDatabase("qlphong.db");

        database = openOrCreateDatabase("qlphong.db", MODE_PRIVATE, null);
        CopyDataBaseFromAsset();

        database.beginTransaction();
        Cursor c = database.query("qlyphong", null, null, null, null, null, null, null);
        c.moveToFirst();
        while(c.isAfterLast() == false){
            if(c.getString(2).equalsIgnoreCase("Căn hộ")){
                mylist.add(new Room(c.getString(1), c.getString(2), c.getString(3), c.getString(4), c.getString(5), c.getString(6)));
            }
            else {
                mylist2.add(new Room(c.getString(1), c.getString(2), c.getString(3), c.getString(4), c.getString(5), c.getString(6)));
            }
            c.moveToNext();
        }
        c.close();
        database.setTransactionSuccessful();
        database.endTransaction();
        database.close();
        ArrayList<Room> phongTroDaThue = new ArrayList<>();
        ArrayList<Room> canHoDaThue = new ArrayList<>();
        for (Room room: mylist) {
            if(room.getTrangThai().equalsIgnoreCase("Đã thuê")){
                phongTroDaThue.add(room);
            }
        }
        mylist.removeAll(phongTroDaThue);
        mylist.addAll(phongTroDaThue);
        for (Room room: mylist2) {
            if(room.getTrangThai().equalsIgnoreCase("Đã thuê")){
                canHoDaThue.add(room);
            }
        }
        mylist2.removeAll(canHoDaThue);
        mylist2.addAll(canHoDaThue);

        myadapter = new MyArrayAdapter(MainActivity.this, R.layout.canho, mylist);
        lv.setAdapter(myadapter);
        mytab.setup();
        TabHost.TabSpec spec1, spec2;

        spec1 = mytab.newTabSpec("t1");
        spec1.setContent(R.id.tab1);
        spec1.setIndicator("Căn hộ", null);
        mytab.addTab(spec1);


        myadapter2 = new MyArrayAdapter(MainActivity.this, R.layout.canho, mylist2);
        lv2.setAdapter(myadapter2);
        spec2 = mytab.newTabSpec("t2");
        spec2.setContent(R.id.tab2);
        spec2.setIndicator("Phòng trọ");
        mytab.addTab(spec2);

        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int i, long l) {
                Room a = mylist.get(i);
                Bundle bundle = new Bundle();
                Intent intent = new Intent(MainActivity.this, info_activity.class);
                intent.putExtra("room_index", a );
                startActivity(intent);
            }
        });

        lv2.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int i, long l) {
                Room a = mylist2.get(i);
                Intent intent = new Intent(MainActivity.this, info_activity.class);
                intent.putExtra("room_index", a );
                startActivity(intent);
            }
        });

        imgbtnSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String data = edtSearch.getText().toString();
                ArrayList<Room> searchResults = new ArrayList<>();
                for (Room room : mylist) {
                    if (data.equalsIgnoreCase(room.getDiaChi())) {
                        searchResults.add(room);
                    }
                }
                for (Room room : mylist2) {
                    if (data.equalsIgnoreCase(room.getDiaChi())) {
                        searchResults.add(room);
                    }
                }
                if (!searchResults.isEmpty()){
                    Intent intent = new Intent(MainActivity.this, find_result.class);
                    intent.putExtra("search_results", searchResults);
                    startActivity(intent);
                } else {
                    AlertDialog.Builder alertDialog = new AlertDialog.Builder(MainActivity.this);
                    alertDialog.setTitle("Thông báo!");
                    alertDialog.setMessage("Không có phòng nào tại vị trí bạn muốn tìm");
                    alertDialog.setIcon(R.drawable.bcd);
                    alertDialog.setPositiveButton("Trở lại", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                        }
                    });
                    alertDialog.show();
                }
            }
        });
    }
    private void processCopy() {
        //private app
        File dbFile = getDatabasePath(DATABASE_NAME);
        if (!dbFile.exists())
        {
            try{CopyDataBaseFromAsset();
                Toast.makeText(this, "Copying sucess from Assets folder", Toast.LENGTH_LONG).show();
            }
            catch (Exception e){
                Toast.makeText(this, e.toString(), Toast.LENGTH_LONG).show();
            }
        }

    }
    private String getDatabasePath() {
        return getApplicationInfo().dataDir + DB_PATH_SUFFIX+ DATABASE_NAME;
    }

    public void CopyDataBaseFromAsset() {
        // TODO Auto-generated method stub
        try {
            InputStream myInput;
            myInput = getAssets().open(DATABASE_NAME);
            // Path to the just created empty db
            String outFileName = getDatabasePath();
            // if the path doesn't exist first, create it
            File f = new File(getApplicationInfo().dataDir + DB_PATH_SUFFIX);
            if (!f.exists())
                f.mkdir();
            // Open the empty db as the output stream
            OutputStream myOutput = new FileOutputStream(outFileName);
            // transfer bytes from the inputfile to the outputfile
            // Truyền bytes dữ liệu từ input đến output
            int size = myInput.available();
            byte[] buffer = new byte[size];
            myInput.read(buffer);
            myOutput.write(buffer);
            // Close the streams
            myOutput.flush();
            myOutput.close();
            myInput.close();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
}