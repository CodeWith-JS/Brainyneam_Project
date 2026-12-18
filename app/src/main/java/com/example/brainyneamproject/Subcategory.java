package com.example.brainyneamproject;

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


    int[] subcategoryIdArray = {1, 2, 3, 4, 5, 6, 7, 8, 9};
    int[] categoryIdArray = {1, 1, 1, 2, 2, 2, 3, 3, 3};
    String[] subcategoryNameArray = {"Earbuds", "Headphones", "Mobile Phone",
            "Shirts", "Jeans", "T-shirts",
            "Fiction", "Horror", "Novel"};
    int[] subcategoryImageArray = {R.drawable.earbuds, R.drawable.headphone, R.drawable.mobile,
            R.drawable.shirt, R.drawable.jeans, R.drawable.thsirt,
            R.drawable.fiction, R.drawable.horror, R.drawable.novel};


    ArrayList<Integer> idList = new ArrayList<>();
    ArrayList<String> nameList = new ArrayList<>();
    ArrayList<Integer> imageList = new ArrayList<>();

    RecyclerView recyclerView;
    TextView title;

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


        for (int i = 0; i < subcategoryIdArray.length; i++) {
            if (categoryIdArray[i] == selectedCategoryId) {
                idList.add(subcategoryIdArray[i]);
                nameList.add(subcategoryNameArray[i]);
                imageList.add(subcategoryImageArray[i]);
            }
        }

        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL));

        Subcategoryadapter adapter = new Subcategoryadapter(Subcategory.this, idList, nameList, imageList);
        recyclerView.setAdapter(adapter);
    }
}