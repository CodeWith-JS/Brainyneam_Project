package com.example.brainyneamproject;

import android.content.Context;
import android.content.Intent;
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
    ArrayList<SubcategoryList> arrayList;
    Class<?> nextScreen;   // click par konsi screen khulegi

    public Subcategoryadapter(Context context, ArrayList<SubcategoryList> arrayList, Class<?> nextScreen) {
        this.context = context;
        this.arrayList = arrayList;
        this.nextScreen = nextScreen;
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
        holder.image.setImageResource(arrayList.get(position).getImage());
        holder.name.setText(arrayList.get(position).getName());

        SubcategoryList item = arrayList.get(position);
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, nextScreen);
            intent.putExtra("id", item.getId());
            intent.putExtra("name", item.getName());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }
}