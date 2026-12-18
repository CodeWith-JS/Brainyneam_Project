package com.example.brainyneamproject;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Subcategoryadapter extends RecyclerView.Adapter<Subcategoryadapter.ViewHolder> {
    Context context;
    ArrayList<Integer> idList, imageList;
    ArrayList<String> nameList;

    public Subcategoryadapter(Context context, ArrayList<Integer> idList, ArrayList<String> nameList, ArrayList<Integer> imageList) {
        this.context = context;
        this.idList = idList;
        this.nameList = nameList;
        this.imageList = imageList;
    }

    @NonNull
    @Override
    public Subcategoryadapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.activity_itemsubcategory, parent, false);
        return new ViewHolder(view);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView name;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.item_subcategory_image);
            name = itemView.findViewById(R.id.item_subcategory_name);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull Subcategoryadapter.ViewHolder holder, int position) {
        holder.image.setImageResource(imageList.get(position));
        holder.name.setText(nameList.get(position));
    }

    @Override
    public int getItemCount() {
        return idList.size();
    }
}