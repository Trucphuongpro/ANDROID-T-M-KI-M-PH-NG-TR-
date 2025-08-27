package com.example.dacn_cr424ag_huynhvutrucphuong_4237;



import android.app.Activity;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class MyArrayAdapter extends ArrayAdapter<Room> {
    Activity context;
    int idlayout;
    ArrayList<Room> mylist;

    public MyArrayAdapter(Activity context, int idlayout, ArrayList<Room> mylist) {
        super(context, idlayout, mylist);
        this.context = context;
        this.idlayout = idlayout;
        this.mylist = mylist;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater myflacter = context.getLayoutInflater();


        convertView = myflacter.inflate(idlayout, null);
        Room myroom = mylist.get(position);
        ImageView img_room = convertView.findViewById(R.id.imgCanHo);
        Uri imageUri = Uri.parse(myroom.getImageRoom());
        Picasso.with(context).load(imageUri)
                .placeholder(R.drawable.logo)
                .error(android.R.drawable.ic_dialog_info)
                .into(img_room);
        TextView txt_loai = convertView.findViewById(R.id.txtLoai);
        txt_loai.setText(myroom.getLoai());
        TextView txt_diaChi = convertView.findViewById(R.id.txtDiaChi);
        txt_diaChi.setText(myroom.getDiaChi());
        TextView txt_sdt = convertView.findViewById(R.id.txtSdt);
        txt_sdt.setText(myroom.getSdt());
        TextView txt_trangThai = convertView.findViewById(R.id.txtTrangThai);
        txt_trangThai.setText(myroom.getTrangThai());

        return convertView;
    }


}
