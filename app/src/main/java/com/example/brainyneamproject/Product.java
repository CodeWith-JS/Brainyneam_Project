package com.example.brainyneamproject;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import java.util.ArrayList;

public class Product extends AppCompatActivity {

    // har row = ek product
    // order: prodId, subId, name, brand, image (drawable ka naam), prodDesc, originalPrice, discountPrice
    Object[][] products = {
            // {prodId, subId, name, brand, image (drawable ka naam), prodDesc, originalPrice, discountPrice}
            // Earbuds (subId 1)
            {1, 1, "Noise Aura", "Noise", "noiseaura", "Noise Aura Prod Description", 1000, 800},
            {2, 1, "Boat 120", "boAt", "boat120", "Boat 120 Prod Description", 2000, 1800},
            {3, 1, "Airpodes Pro", "Apple", "airpodspro2", "Airpodes Pro Prod Description", 3000, 2800},
            {4, 1, "One Plus", "OnePlus", "oneplus", "One Plus Prod Description", 4000, 3800},
            {5, 1, "Redmi", "Redmi", "redmi", "Redmi Prod Description", 5000, 4800},
            {6, 1, "Sony", "Sony", "sony", "Sony Prod Description", 6000, 5800},
            {7, 1, "Noise ", "Noise", "noise", "Noise Headphone Prod Description", 7000, 6800},

            // Headphones (subId 2)
            {8, 2, "Airpodes Max", "Apple", "airpods_max", "Airpodes Max Prod Description", 8000, 7800},
            {9, 2, "Sony Headphone", "Sony", "sony_headphones", "Sony Headphone Prod Description", 9000, 8800},
            {10, 2, "Boat HeadPhones", "Boat", "boat_headphones", "Boat Beat Headphones In Market ", 2999, 1299},
            {11, 2, "zebronics ", "zebronics", "zebronics_headphones", "Wireless Headphones", 2999, 1599},

            // Mobile Phone (subId 3)
            {12, 3, "Vivo X500 ", "Vivo", "vivo_x500e", "Vivo Phone Best for daily Use ", 90000, 80000},
            {13, 3, "Realme GT", "Realme", "realme_gt", "Realme Best for Camera And Ui ", 30000, 25000},
            {14, 3, "OnePlus 12R", "OnePlus", "oneplus_12r", "OnePlus Best for Performance And Battery ", 40000, 35999},
            {15, 3, "Redmi Note 13 Pro", "Xiaomi", "redmi_note_13_pro", "Redmi Best for Display And Charging ", 26000, 21999},

            // Shirts (subId 4)
            {16, 4, "Allen Solly Casual Shirt", "Allen Solly", "allen_solly_casual", "For office and weekends", 2299, 1599},
            {17, 4, "Van Heusen Formal Shirt", "Van Heusen", "van_heusen_formal", "Crisp fit and fabric", 2499, 1799},
            {18, 4, "Peter England Check Shirt", "Peter England", "peter_england_check", "Value and comfort", 1899, 1199},
            {19, 4, "Arrow Slim Fit Linen Shirt", "Arrow", "arrow_linen_shirt", "Breathable for summer", 2799, 1999},

            // Jeans (subId 5)
            {20, 5, "Levi's 511 Slim Fit", "Levi's", "levis_511_slim", "Best for comfort and fit", 3599, 2499},
            {21, 5, "Wrangler Skinny Jeans", "Wrangler", "wrangler_skinny", "Best for stretch and durability", 2999, 1999},
            {22, 5, "Spykar Tapered Fit", "Spykar", "spykar_tapered", "Best for style and denim quality", 2799, 1799},
            {23, 5, "Pepe Jeans Regular Fit", "Pepe Jeans", "pepe_regular_fit", "Best for daily wear", 3199, 2199},

            // T-shirts (subId 6)
            {24, 6, "Puma Essentials Cotton Tee", "Puma", "puma_essentials_tee", "Soft and breathable fabric", 1299, 799},
            {25, 6, "Adidas Graphic Crew Tee", "Adidas", "adidas_graphic_tee", "Sporty look and comfort", 1599, 999},
            {26, 6, "U.S. Polo Assn. Polo Tee", "U.S. Polo Assn.", "uspa_polo_tee", "Casual smart fit", 1999, 1299},
            {27, 6, "H&M Relaxed Fit Tee", "H&M", "hm_relaxed_tee", "Minimal style for daily use", 999, 699},

            // Books: brand column holds the author
            //fiction
            {28, 7, "The Alchemist", "Paulo Coelho", "alchemist", "A story about following your dreams", 399, 299},
            {29, 7, "The Kite Runner", "Khaled Hosseini", "kite_runner", "A story of friendship and redemption", 499, 349},
            //horror
            {30, 8, "Dracula", "Bram Stoker", "dracula", "Classic vampire horror", 299, 199},
            {31, 8, "It", "Stephen King", "it_book", "Horror in a small town", 899, 699},
            //novel
            {32, 9, "Pride and Prejudice", "Jane Austen", "pride_prejudice", "Classic romance novel", 299, 199},
            {33, 9, "The Guide", "R. K. Narayan", "the_guide", "A tour guide's unusual journey", 350, 275},

            // Furniture
            //sofa
            {34, 10, "3 Seater Sofa", "Nilkamal", "sofa_3seater", "Comfortable fabric sofa", 25000, 18999},
            {35, 10, "L Shape Sofa", "Godrej Interio", "sofa_lshape", "Spacious corner sofa", 45000, 37999},
            //dinner table set
            {36, 11, "Opalware Dinner Set", "Larah", "larah_dinnerset", "Light and durable set", 2999, 2199},
            {37, 11, "Melamine Dinner Set", "Cello", "cello_dinnerset", "Everyday family set", 2499, 1799},
            //chair
            {38, 12, "Office Chair", "Green Soul", "office_chair", "Back support for long sitting", 9999, 6999},
            {39, 12, "Plastic Chair", "Supreme", "plastic_chair", "Strong and stackable", 1200, 899}


    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_subcategory);   // same layout reuse
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        RecyclerView recyclerView = findViewById(R.id.subcategory_recycler_view);
        TextView title = findViewById(R.id.subcategory_title);
        title.setText(getIntent().getStringExtra("name"));

        // database open + table create
        SQLiteDatabase db = openOrCreateDatabase(Constaint.DBNAME, MODE_PRIVATE, null);
        db.execSQL(Constaint.CREATE_PRODUCT_TABLE);

        // saare product insert (same prodId ho to update ho jayega)
        for (Object[] product : products) {
            db.execSQL("INSERT OR REPLACE INTO product VALUES(?, ?, ?, ?, ?, ?, ?, ?)", product);
        }

        // sirf selected subcategory ke product fetch
        ArrayList<SubcategoryList> arrayList = new ArrayList<>();
        int selectedSubId = getIntent().getIntExtra("id", 0);
        Cursor c = db.rawQuery("SELECT prodId, name, image FROM product WHERE subId = ?",
                new String[]{String.valueOf(selectedSubId)});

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