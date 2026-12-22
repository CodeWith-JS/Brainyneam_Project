package com.example.brainyneamproject;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import java.util.ArrayList;

public class Product extends AppCompatActivity {

    // product data
    int[] prodId = {1,2,3,4,5,6,7,8,9};
    int[] subId = {1,1,1,1,1,1,1,2,2};   // 1 = Earbuds, 2 = Headphones, 3 = Mobile Phone
    String[] name = {"Noise Aura", "Boat 120", "Airpodes Pro",
            "One Plus", "Redmi", "Sony",
            "Noise Headphone", "Airpodes Max", "Sony Headphone"};
    String[] brand = {"Noise", "boAt", "Apple",
            "OnePlus", "Redmi", "Sony",
            "Noise", "Apple", "Sony"};
    int[] image = {R.drawable.noiseaura, R.drawable.boat120, R.drawable.airpodspro2,
            R.drawable.oneplus, R.drawable.redmi, R.drawable.sony,
            R.drawable.noise, R.drawable.airpods_max, R.drawable.sony_headphones};
    String[] prodDesc = {"Noise Aura Prod Description", "Boat 120 Prod Description", "Airpodes Pro Prod Description",
            "One Plus Prod Description", "Redmi Prod Description", "Sony Prod Description",
            "Noise Headphone Prod Description", "Airpodes Max Prod Description", "Sony Headphone Prod Description"};
    int[] originalPrice = {1000, 2000, 3000, 4000, 5000, 6000, 7000, 8000, 9000};
    int[] discountPrice = {800, 1800, 2800, 3800, 4800, 5800, 6800, 7800, 8800};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_subcategory);   // same layout reuse

        RecyclerView recyclerView = findViewById(R.id.subcategory_recycler_view);
        TextView title = findViewById(R.id.subcategory_title);
        title.setText(getIntent().getStringExtra("name"));

        SQLiteDatabase db = openOrCreateDatabase(Constaint.DBNAME, MODE_PRIVATE, null);
        db.execSQL(Constaint.CREATE_PRODUCT_TABLE);

        for (int i = 0; i < prodId.length; i++) {
            db.execSQL("INSERT OR REPLACE INTO product VALUES(?, ?, ?, ?, ?, ?, ?, ?)",
                    new Object[]{prodId[i], subId[i], name[i], brand[i],
                            getResources().getResourceEntryName(image[i]),   // drawable ka naam
                            prodDesc[i], originalPrice[i], discountPrice[i]});
        }

        ArrayList<SubcategoryList> arrayList = new ArrayList<>();
        int subId = getIntent().getIntExtra("id", 0);
        Cursor c = db.rawQuery("SELECT prodId, name, image FROM product WHERE subId = ?",
                new String[]{String.valueOf(subId)});
        while (c.moveToNext()) {
            SubcategoryList list = new SubcategoryList();
            list.setId(c.getInt(0));
            list.setName(c.getString(1));
            list.setImage(getResources().getIdentifier(c.getString(2), "drawable", getPackageName()));
            arrayList.add(list);
        }
        c.close();

        if (arrayList.isEmpty()) {
            title.setText("No products yet");
        }

        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL));
        recyclerView.setAdapter(new Subcategoryadapter(this, arrayList, ProductDetail.class));
    }
}