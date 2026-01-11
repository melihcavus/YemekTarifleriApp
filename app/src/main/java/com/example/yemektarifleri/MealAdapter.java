package com.example.yemektarifleri;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.yemektarifleri.models.Meal;
import java.util.List;

public class MealAdapter extends RecyclerView.Adapter<MealAdapter.MealViewHolder> {

    private List<Meal> mealList;

    public MealAdapter(List<Meal> mealList) {
        this.mealList = mealList;
    }

    @NonNull
    @Override
    public MealViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_meal, parent, false);
        return new MealViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MealViewHolder holder, int position) {
        Meal meal = mealList.get(position);
        holder.title.setText(meal.name);
        holder.category.setText(meal.category);

        Glide.with(holder.itemView.getContext()).load(meal.imageUrl).into(holder.image);

        // 1. KISA TIKLAMA: Favorilere Ekleme
        holder.itemView.setOnClickListener(v -> {
            AppDatabase db = AppDatabase.getInstance(v.getContext());
            db.mealDao().insertFavorite(meal);
            android.widget.Toast.makeText(v.getContext(),
                    meal.name + " Favorilere Eklendi!", android.widget.Toast.LENGTH_SHORT).show();
        });

        // 2. UZUN BASMA: Favorilerden Silme (Hata buradaydı, dışarı aldık)
        holder.itemView.setOnLongClickListener(v -> {
            AppDatabase db = AppDatabase.getInstance(v.getContext());
            db.mealDao().deleteFavorite(meal);

            // Listeyi anlık güncellemek için (Sadece favoriler sayfasındaysak anlamlıdır)
            // mealList.remove(position);
            // notifyItemRemoved(position);

            android.widget.Toast.makeText(v.getContext(),
                    meal.name + " Favorilerden Silindi!", android.widget.Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return mealList.size();
    }

    public static class MealViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView title, category;

        public MealViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.mealImage);
            title = itemView.findViewById(R.id.mealTitle);
            category = itemView.findViewById(R.id.mealCategory);
        }
    }
}