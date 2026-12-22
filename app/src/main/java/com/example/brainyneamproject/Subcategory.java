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

    // ye arrays sirf pehli baar database me data insert karne ke liye hain
    int[] subcategoryIdArray = {1, 2, 3, 4, 5, 6, 7, 8 , 9 , 10 , 11 , 12 };
    int[] categoryIdArray = {1, 1, 1, 2, 2, 2, 3, 3, 3 , 4 , 4 , 4};
    String[] subcategoryNameArray = {"Earbuds", "Headphones", "Mobile Phone",
            "Shirts", "Jeans", "T-shirts",
            "Fiction", "Horror", "Novel","sofa","dinnerset","chair"};
    String[] subcategoryImageArray = {"earbuds", "headphone", "mobile",
            "shirt", "jeans", "thsirt",
            "fiction", "horror", "novel","sofa","dinnerset","chair"};   // drawable ke naam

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

        // subcategory pehle se na ho tabhi insert karo
        for (int i = 0; i < subcategoryIdArray.length; i++) {
            String checkSub = "SELECT * FROM subcategory WHERE subcategoryName = ? AND categoryId = ?";
            Cursor checkCursor = db.rawQuery(checkSub, new String[]{subcategoryNameArray[i], String.valueOf(categoryIdArray[i])});

            if (checkCursor.getCount() == 0) {
                String insertSub = "INSERT INTO subcategory(subcategoryId, categoryId, subcategoryName, subcategoryImage) VALUES(?, ?, ?, ?)";
                db.execSQL(insertSub, new Object[]{subcategoryIdArray[i], categoryIdArray[i], subcategoryNameArray[i], subcategoryImageArray[i]});
            }
            checkCursor.close();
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