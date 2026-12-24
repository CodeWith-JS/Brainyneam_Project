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

public class Subcategory extends AppCompatActivity {

    // har row = ek subcategory
    // {subcategoryId, categoryId, subcategoryName, subcategoryImage (drawable ka naam)}
    Object[][] subcategories = {
            // Electronics
            {1, 1, "Earbuds", "earbuds"},
            {2, 1, "Headphones", "headphone"},
            {3, 1, "Mobile Phone", "mobile"},

            // Clothes
            {4, 2, "Shirts", "shirt"},
            {5, 2, "Jeans", "jeans"},
            {6, 2, "T-shirts", "thsirt"},

            // Books
            {7, 3, "Fiction", "fiction"},
            {8, 3, "Horror", "horror"},
            {9, 3, "Novel", "novel"},

            // Furniture
            {10, 4, "Sofa", "sofa"},
            {11, 4, "Dinner Set", "dinnerset"},
            {12, 4, "Chair", "chair"}
    };

    RecyclerView recyclerView;
    TextView title;
    SQLiteDatabase db;
    ArrayList<SubcategoryList> arrayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_subcategory);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        recyclerView = findViewById(R.id.subcategory_recycler_view);
        title = findViewById(R.id.subcategory_title);

        int selectedCategoryId = getIntent().getIntExtra("categoryId", 0);
        String categoryName = getIntent().getStringExtra("categoryName");
        if (categoryName != null) {
            title.setText(categoryName);
        }

        // database open + table create
        db = openOrCreateDatabase(Constaint.DBNAME, MODE_PRIVATE, null);
        db.execSQL(Constaint.CREATE_SUBCATEGORY_TABLE);

        // saari subcategory insert (same id ho to update ho jayegi)
        for (Object[] subcategory : subcategories) {
            db.execSQL("INSERT OR REPLACE INTO subcategory VALUES(?, ?, ?, ?)", subcategory);
        }

        // sirf selected category ke subcategory fetch
        arrayList = new ArrayList<>();

        String fetchSub = "SELECT * FROM subcategory WHERE categoryId = ?";
        Cursor sub = db.rawQuery(fetchSub, new String[]{String.valueOf(selectedCategoryId)});

        if (sub.getCount() > 0) {
            while (sub.moveToNext()) {
                SubcategoryList list = new SubcategoryList();
                list.setId(sub.getInt(0));
                list.setCategoryId(sub.getInt(1));
                list.setName(sub.getString(2));
                list.setImage(getResources().getIdentifier(sub.getString(3), "drawable", getPackageName()));
                arrayList.add(list);
            }
        }
        sub.close();

        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL));

        Subcategoryadapter adapter = new Subcategoryadapter(Subcategory.this, arrayList, Product.class);
        recyclerView.setAdapter(adapter);
    }
}