package com.example.yemektarifleri;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.example.yemektarifleri.models.Meal;

@Database(entities = {Meal.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    public abstract MealDao mealDao();

    private static AppDatabase instance;

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "meal_db")
                    .allowMainThreadQueries() // Basitlik için ana iş parçacığında izin veriyoruz
                    .build();
        }
        return instance;
    }
}