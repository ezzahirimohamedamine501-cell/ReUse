/*
 * Projet : ReUse
 * Fichier : FavoritesActivity.java
 * Description : Liste des articles favoris (ouverture et retrait avec mise à jour)
 * Responsable(s) :
 * - AIT SAYD Saad
 */
package com.example.reuse.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.reuse.R;
import com.example.reuse.adapter.ProductAdapter;
import com.example.reuse.data.DataStore;
import com.example.reuse.model.Product;
import com.example.reuse.util.BottomNav;

import java.util.ArrayList;
import java.util.List;

public class FavoritesActivity extends BaseActivity {
    private final List<Product> favorites = new ArrayList<>();
    private ProductAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);
        enableUp();

        ListView list = findViewById(R.id.listFavorites);
        TextView txtEmpty = findViewById(R.id.txtEmpty);

        adapter = new ProductAdapter(this, favorites, ProductAdapter.MODE_FAVORITES);
        list.setAdapter(adapter);
        list.setEmptyView(txtEmpty);

        list.setOnItemClickListener((parent, view, position, id) -> {
            Product p = favorites.get(position);
            Intent intent = new Intent(this, ProductDetailActivity.class);
            intent.putExtra("productId", p.id);
            intent.putExtra("title", p.title);
            intent.putExtra("price", p.price);
            intent.putExtra("condition", p.condition);
            intent.putExtra("category", p.category);
            intent.putExtra("description", p.description);
            startActivity(intent);
        });

        // Clic sur le cœur : retire l'article des favoris et met à jour la liste
        adapter.setActionListener((product, anchor) -> {
            DataStore.get().toggleFavorite(product.id);
            refresh();
            Toast.makeText(this, R.string.removed_favorite, Toast.LENGTH_SHORT).show();
        });

        BottomNav.setup(this, BottomNav.FAVORITES);
    }

    @Override
    protected void onResume() {
        super.onResume();
        refresh();
    }

    private void refresh() {
        favorites.clear();
        favorites.addAll(DataStore.get().getFavorites());
        adapter.notifyDataSetChanged();
    }
}
