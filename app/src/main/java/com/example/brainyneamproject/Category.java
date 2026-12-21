package com.example.brainyneamproject;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import java.util.ArrayList;

public class Category extends AppCompatActivity {

    // ids must match categoryId in subcategory table (1 = Electronics, 2 = Clothes, 3 = Books)
    // ye arrays sirf pehli baar database me data insert karne ke liye hain
    int[] idArray = {1, 2, 3, 4 };
    String[] nameArray = {"Electronics", "Clothes", "Books","Furniture"};
    String[] imageArray = {"mobiles", "shirt", "fiction","furniture"};   // drawable ke naam

    RecyclerView recyclerView;
    SQLiteDatabase db;
    ArrayList<CategoryList> arrayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_category);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        recyclerView = findViewById(R.id.category_recycler_view);

        // database open + table create
        db = openOrCreateDatabase(Constaint.DBNAME, MODE_PRIVATE, null);
        db.execSQL(Constaint.CREATE_USER_TABLE);
        db.execSQL(Constaint.CREATE_CATEGORY_TABLE);

        // category pehle se na ho tabhi insert karo
        for (int i = 0; i < idArray.length; i++) {
            String checkCategory = "SELECT * FROM category WHERE categoryName = ?";
            Cursor checkCursor = db.rawQuery(checkCategory, new String[]{nameArray[i]});

            if (checkCursor.getCount() == 0) {
                String insertCategory = "INSERT INTO category(categoryId, categoryName, categoryImage) VALUES(?, ?, ?)";
                db.execSQL(insertCategory, new Object[]{idArray[i], nameArray[i], imageArray[i]});
            }
            checkCursor.close();
        }

        // database se category fetch
        arrayList = new ArrayList<>();

        String fetchCategory = "SELECT * FROM category";
        Cursor category = db.rawQuery(fetchCategory, null);

        if (category.getCount() > 0) {
            while (category.moveToNext()) {
                CategoryList list = new CategoryList();
                list.setId(category.getInt(0));
                list.setName(category.getString(1));
                // drawable ke naam se image ka id nikalo
                list.setImage(getResources().getIdentifier(category.getString(2), "drawable", getPackageName()));
                arrayList.add(list);
            }
        }
        category.close();

//        recyclerView.setLayoutManager(new LinearLayoutManager(Category.this));
        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL));
//        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(3, StaggeredGridLayoutManager.HORIZONTAL));

        CategoryAdapter adapter = new CategoryAdapter(Category.this, arrayList);
        recyclerView.setAdapter(adapter);
    }
}