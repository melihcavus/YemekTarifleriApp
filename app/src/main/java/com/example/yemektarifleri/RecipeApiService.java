package com.example.yemektarifleri;

import com.example.yemektarifleri.models.MealResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface RecipeApiService {

    // Postman'de test ettiğimiz chicken araması için metot
    @GET("search.php")
    Call<MealResponse> searchMeals(@Query("s") String query);

    // Uygulama açılışında rastgele bir yemek getirmek için
    @GET("random.php")
    Call<MealResponse> getRandomMeal();
}