/*
 * Projet : ReUse
 * Fichier : HomeActivity.java
 * Description : Catalogue des annonces : recherche, filtre, menu d’options et cycle de vie
 * Responsable(s) :
 * - DAHANI Anas
 */
package com.example.reuse.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.reuse.R;
import com.example.reuse.adapter.ProductAdapter;
import com.example.reuse.data.DataStore;
import com.example.reuse.model.Product;
import com.example.reuse.util.BottomNav;

import java.util.ArrayList;
import java.util.List;

/**
 * Catalogue des annonces. Cette activité redéfinit les méthodes du cycle de vie
 * (onStart, onResume, onPause, onStop, onDestroy) : voir le Logcat (filtre "ReUse-Home").
 */
public class HomeActivity extends AppCompatActivity {
    private static final String TAG = "ReUse-Home";
    private static final String KEY_QUERY = "query";

    private final List<Product> displayed = new ArrayList<>();
    private ProductAdapter adapter;
    private EditText edtSearch;
    private Spinner spinCategory;
    private String userName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        Log.d(TAG, "onCreate (savedInstanceState = " + (savedInstanceState == null ? "null" : "présent") + ")");

        userName = getIntent().getStringExtra("userName");
        if (userName == null && DataStore.get().currentUser != null) {
            userName = DataStore.get().currentUser.name;
        }
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowCustomEnabled(true);
            getSupportActionBar().setCustomView(R.layout.view_header_logo);
            getSupportActionBar().setDisplayShowTitleEnabled(false);
            View custom = getSupportActionBar().getCustomView();
            if (custom != null) {
                ImageView img = custom.findViewById(R.id.imgHeaderLogo);
                if (img != null) {
                    android.view.animation.Animation anim = android.view.animation.AnimationUtils.loadAnimation(this, R.anim.anim_logo_pulse);
                    img.startAnimation(anim);
                }
            }
            if (userName != null) {
                getSupportActionBar().setSubtitle(getString(R.string.home_hello, userName));
            }
        }

        edtSearch = findViewById(R.id.edtSearch);
        spinCategory = findViewById(R.id.spinCategory);
        ListView listProducts = findViewById(R.id.listProducts);
        TextView txtEmpty = findViewById(R.id.txtEmpty);

        adapter = new ProductAdapter(this, displayed, ProductAdapter.MODE_HOME);
        listProducts.setAdapter(adapter);
        listProducts.setEmptyView(txtEmpty);

        ArrayAdapter<CharSequence> catAdapter = ArrayAdapter.createFromResource(this,
                R.array.categories_filter, android.R.layout.simple_spinner_item);
        catAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinCategory.setAdapter(catAdapter);

        spinCategory.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                refresh();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });

        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) { }

            @Override
            public void afterTextChanged(Editable s) {
                refresh();
            }
        });

        listProducts.setOnItemClickListener((parent, view, position, id) -> {
            Product p = displayed.get(position);
            Intent intent = new Intent(HomeActivity.this, ProductDetailActivity.class);
            intent.putExtra("productId", p.id);
            intent.putExtra("title", p.title);
            intent.putExtra("price", p.price);
            intent.putExtra("condition", p.condition);
            intent.putExtra("category", p.category);
            intent.putExtra("description", p.description);
            startActivity(intent);
        });

        adapter.setActionListener((product, anchor) -> {
            boolean added = DataStore.get().toggleFavorite(product.id);
            adapter.notifyDataSetChanged();
            Toast.makeText(this, added ? R.string.added_favorite : R.string.removed_favorite,
                    Toast.LENGTH_SHORT).show();
        });

        BottomNav.setup(this, BottomNav.EXPLORE);

        if (savedInstanceState != null) {
            edtSearch.setText(savedInstanceState.getString(KEY_QUERY, ""));
        }
        showPublishedMessage(getIntent());
        refresh();
    }

    private void refresh() {
        Object selected = spinCategory.getSelectedItem();
        String category = selected == null ? "" : selected.toString();
        displayed.clear();
        displayed.addAll(DataStore.get().search(category, edtSearch.getText().toString(),
                getString(R.string.category_all)));
        adapter.notifyDataSetChanged();
    }

    private void showPublishedMessage(Intent intent) {
        String newTitle = intent.getStringExtra("newTitle");
        if (newTitle != null) {
            Toast.makeText(this, getString(R.string.home_published, newTitle), Toast.LENGTH_LONG).show();
            intent.removeExtra("newTitle");
        }
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        showPublishedMessage(intent);
    }

    // ---------------- Menu d'options ----------------
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_home, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_sell) {
            Intent intent = new Intent(this, AddProductActivity.class);
            intent.putExtra("userName", userName);
            startActivity(intent);
            return true;
        } else if (id == R.id.action_favorites) {
            startActivity(new Intent(this, FavoritesActivity.class));
            return true;
        } else if (id == R.id.action_my_listings) {
            Intent intent = new Intent(this, MyListingsActivity.class);
            intent.putExtra("userName", userName);
            startActivity(intent);
            return true;
        } else if (id == R.id.action_profile) {
            Intent intent = new Intent(this, ProfileActivity.class);
            intent.putExtra("userName", userName);
            startActivity(intent);
            return true;
        } else if (id == R.id.action_about) {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.about_title)
                    .setMessage(R.string.about_message)
                    .setPositiveButton(R.string.ok, null)
                    .show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // ---------------- Cycle de vie ----------------
    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart : l'activité devient visible");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "onRestart : retour après onStop (activité conservée)");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume : l'activité est au premier plan");
        refresh(); // actualise la liste (favoris, annonces publiées ou vendues)
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause : l'activité perd le premier plan");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop : l'activité n'est plus visible");
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(KEY_QUERY, edtSearch.getText().toString());
        Log.d(TAG, "onSaveInstanceState : sauvegarde de la recherche");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy : isChangingConfigurations = " + isChangingConfigurations());
    }
}
