package com.example.brainyneamproject;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

public class Category extends AppCompatActivity {

    // ids must match categoryIdArray in Subcategory.java (1 = Electronics, 2 = Clothes, 3 = Books)
    int[] idArray = {1, 2, 3};
    String[] nameArray = {"Electronics", "Clothes", "Books"};

    // drawable se image select karo (same order as nameArray)
    int[] imageArray = {R.drawable.mobiles, R.drawable.shirt, R.drawable.fiction};

    RecyclerView recyclerView;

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

        recyclerView.setLayoutManager(new LinearLayoutManager(Category.this));
//        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL));
//        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(3, StaggeredGridLayoutManager.HORIZONTAL));

        CategoryAdapter adapter = new CategoryAdapter(Category.this, idArray, nameArray, imageArray);
        recyclerView.setAdapter(adapter);
    }
}