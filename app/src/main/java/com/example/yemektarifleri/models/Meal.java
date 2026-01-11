package com.example.yemektarifleri.models;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.google.gson.annotations.SerializedName;

@Entity(tableName = "favorites") // Tablo adını 'favorites' yaptık
public class Meal {
    @PrimaryKey // Her yemeğin benzersiz bir ID'si olmalı
    @NonNull
    @SerializedName("idMeal")
    public String id;

    @SerializedName("strMeal")
    public String name;

    @SerializedName("strCategory")
    public String category;

    @SerializedName("strInstructions")
    public String instructions;

    @SerializedName("strMealThumb")
    public String imageUrl;
}