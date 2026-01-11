package com.example.yemektarifleri;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.yemektarifleri.models.Meal;
import java.util.List;

public class FavoritesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);

        RecyclerView recyclerView = findViewById(R.id.favRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Veritabanından favorileri çekiyoruz
        List<Meal> favorites = AppDatabase.getInstance(this).mealDao().getAllFavorites();

        // Aynı adapter'ı kullanabiliriz
        MealAdapter adapter = new MealAdapter(favorites);
        recyclerView.setAdapter(adapter);
    }
}