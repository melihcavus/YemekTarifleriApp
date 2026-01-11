package com.example.yemektarifleri;

import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Intent;
import com.example.yemektarifleri.models.MealResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private MealAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Tasarımdaki RecyclerView'u bul ve ayarla
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // 2. API servisini hazırla
        RecipeApiService apiService = RetrofitClient.getClient().create(RecipeApiService.class);

        // 3. Verileri getir
        fetchMeals(apiService, "chicken");
        findViewById(R.id.btnGoToFavorites).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FavoritesActivity.class);
            startActivity(intent);
        });
    }

    private void fetchMeals(RecipeApiService apiService, String query) {
        Call<MealResponse> call = apiService.searchMeals(query);

        call.enqueue(new Callback<MealResponse>() {
            @Override
            public void onResponse(Call<MealResponse> call, Response<MealResponse> response) {
                if (response.isSuccessful() && response.body() != null && response.body().meals != null) {

                    // 4. Gelen listeyi Adapter'a ver ve listeye bağla
                    adapter = new MealAdapter(response.body().meals);
                    recyclerView.setAdapter(adapter);

                    Log.d("YEMEK_TEST", "Liste başarıyla yüklendi. Adet: " + response.body().meals.size());
                }
            }

            @Override
            public void onFailure(Call<MealResponse> call, Throwable t) {
                Log.e("YEMEK_TEST", "Hata: " + t.getMessage());
            }
        });
    }
}