package com.example.brainyneamproject;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProductDetail extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        ImageView image = findViewById(R.id.detail_image);
        TextView name = findViewById(R.id.detail_name);
        TextView brand = findViewById(R.id.detail_brand);
        TextView price = findViewById(R.id.detail_price);
        TextView desc = findViewById(R.id.detail_desc);

        SQLiteDatabase db = openOrCreateDatabase(Constaint.DBNAME, MODE_PRIVATE, null);
        int prodId = getIntent().getIntExtra("id", 0);
        Cursor c = db.rawQuery("SELECT name, brand, image, prodDesc, originalPrice, discountPrice " +
                "FROM product WHERE prodId = ?", new String[]{String.valueOf(prodId)});

        if (c.moveToFirst()) {
            name.setText(c.getString(0));
            brand.setText("Brand: " + c.getString(1));
            image.setImageResource(getResources().getIdentifier(c.getString(2), "drawable", getPackageName()));
            desc.setText(c.getString(3));
            price.setText("Price: ₹" + c.getInt(5) + "  (MRP ₹" + c.getInt(4) + ")");
        }
        c.close();
    }
}