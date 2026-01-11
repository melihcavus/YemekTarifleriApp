package com.example.yemektarifleri;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import com.example.yemektarifleri.models.Meal;
import java.util.List;

@Dao
public interface MealDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE) // Aynı yemek varsa üstüne yaz
    void insertFavorite(Meal meal);

    @Delete
    void deleteFavorite(Meal meal);

    @Query("SELECT * FROM favorites") // Tüm favorileri getir
    List<Meal> getAllFavorites();
}