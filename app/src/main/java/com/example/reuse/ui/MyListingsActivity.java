/*
 * Projet : ReUse
 * Fichier : MyListingsActivity.java
 * Description : Gestion de mes annonces : PopupMenu, modification, vente, suppression (AlertDialog)
 * Responsable(s) :
 * - EZZAHIRI Mohamed Amine
 */
package com.example.reuse.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

import com.example.reuse.R;
import com.example.reuse.adapter.ProductAdapter;
import com.example.reuse.data.DataStore;
import com.example.reuse.model.Product;
import com.example.reuse.util.BottomNav;

import java.util.ArrayList;
import java.util.List;

public class MyListingsActivity extends BaseActivity {
    private final List<Product> mine = new ArrayList<>();
    private ProductAdapter adapter;
    private String userName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_listings);
        enableUp();

        userName = getIntent().getStringExtra("userName");
        if (userName == null && DataStore.get().currentUser != null) {
            userName = DataStore.get().currentUser.name;
        }

        ListView list = findViewById(R.id.listMyListings);
        TextView txtEmpty = findViewById(R.id.txtEmpty);
        Button btnNew = findViewById(R.id.btnNewListing);

        adapter = new ProductAdapter(this, mine, ProductAdapter.MODE_MY_LISTINGS);
        list.setAdapter(adapter);
        list.setEmptyView(txtEmpty);

        btnNew.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddProductActivity.class);
            intent.putExtra("userName", userName);
            startActivity(intent);
        });

        // PopupMenu associé au bouton "⋮" de chaque ligne
        adapter.setActionListener((product, anchor) -> {
            PopupMenu popup = new PopupMenu(this, anchor);
            popup.getMenuInflater().inflate(R.menu.menu_listing_popup, popup.getMenu());
            popup.setOnMenuItemClickListener(item -> {
                int id = item.getItemId();
                if (id == R.id.action_edit) {
                    Intent intent = new Intent(this, AddProductActivity.class);
                    intent.putExtra("productId", product.id);
                    intent.putExtra("userName", userName);
                    startActivity(intent);
                } else if (id == R.id.action_sold) {
                    product.sold = true;
                    adapter.notifyDataSetChanged();
                    Toast.makeText(this, R.string.marked_sold, Toast.LENGTH_SHORT).show();
                } else if (id == R.id.action_delete) {
                    confirmDelete(product);
                }
                return true;
            });
            popup.show();
        });

        BottomNav.setup(this, BottomNav.MY_LISTINGS);
    }

    private void confirmDelete(final Product product) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.delete_title)
                .setMessage(R.string.delete_message)
                .setPositiveButton(R.string.action_delete, (dialog, which) -> {
                    DataStore.get().remove(product);
                    refresh();
                    Toast.makeText(this, R.string.deleted, Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        refresh();
    }

    private void refresh() {
        mine.clear();
        mine.addAll(DataStore.get().getBySeller(userName));
        adapter.notifyDataSetChanged();
    }
}
