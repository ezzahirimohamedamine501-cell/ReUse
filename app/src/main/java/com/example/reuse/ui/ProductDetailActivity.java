/*
 * Projet : ReUse
 * Fichier : ProductDetailActivity.java
 * Description : Détail d’une annonce : informations, favoris et contact du vendeur
 * Responsable(s) :
 * - AIT SAYD Saad
 */
package com.example.reuse.ui;

import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;

import com.example.reuse.R;
import com.example.reuse.data.DataStore;
import com.example.reuse.model.Product;
import com.example.reuse.util.Categories;
import com.example.reuse.util.Format;

public class ProductDetailActivity extends BaseActivity {
    private Product product;
    private ImageView btnFavoriteTop;
    private Menu optionsMenu;
    private int currentPhotoIndex = 0;
    private final android.os.Handler slideHandler = new android.os.Handler(android.os.Looper.getMainLooper());
    private Runnable slideRunnable;

    private final ActivityResultLauncher<Intent> contactLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    String confirmation = result.getData().getStringExtra("confirmation");
                    if (confirmation != null) {
                        Toast.makeText(this, confirmation, Toast.LENGTH_LONG).show();
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);
        enableUp();

        int id = getIntent().getIntExtra("productId", -1);
        product = DataStore.get().findById(id);
        if (product == null) {
            Toast.makeText(this, R.string.detail_not_found, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Données transmises par Intent (getStringExtra / getDoubleExtra)
        String title = getIntent().getStringExtra("title");
        double price = getIntent().getDoubleExtra("price", product.price);
        String condition = getIntent().getStringExtra("condition");
        String category = getIntent().getStringExtra("category");
        String description = getIntent().getStringExtra("description");

        ImageView imgProduct = findViewById(R.id.imgProduct);
        btnFavoriteTop = findViewById(R.id.btnFavoriteTop);
        Button btnContact = findViewById(R.id.btnContact);

        GradientDrawable tile = new GradientDrawable();
        tile.setColor(Categories.colorFor(category));
        tile.setCornerRadius(20 * getResources().getDisplayMetrics().density);
        imgProduct.setBackground(tile);

        int mainImg = product.imageRes != 0 ? product.imageRes : Categories.imageFor(category);
        final int[] photos;
        if (mainImg == R.drawable.img_fauteuil) {
            photos = new int[] { R.drawable.img_fauteuil_1, R.drawable.img_fauteuil_2, R.drawable.img_fauteuil_3, R.drawable.img_fauteuil_4 };
        } else if (mainImg == R.drawable.img_baskets) {
            photos = new int[] { R.drawable.img_baskets_1, R.drawable.img_baskets_2, R.drawable.img_baskets_3, R.drawable.img_baskets_4 };
        } else if (mainImg == R.drawable.img_livres) {
            photos = new int[] { R.drawable.img_livres_1, R.drawable.img_livres_2, R.drawable.img_livres_3, R.drawable.img_livres_4 };
        } else if (mainImg == R.drawable.img_camera) {
            photos = new int[] { R.drawable.img_camera_1, R.drawable.img_camera_2, R.drawable.img_camera_3, R.drawable.img_camera_4 };
        } else if (mainImg == R.drawable.img_peluche) {
            photos = new int[] { R.drawable.img_peluche_1, R.drawable.img_peluche_2, R.drawable.img_peluche_3, R.drawable.img_peluche_4 };
        } else if (mainImg == R.drawable.img_velo) {
            photos = new int[] { R.drawable.img_velo_1, R.drawable.img_velo_2, R.drawable.img_velo_3, R.drawable.img_velo_4 };
        } else if (mainImg == R.drawable.img_guitare) {
            photos = new int[] { R.drawable.img_guitare_1, R.drawable.img_guitare_2, R.drawable.img_guitare_3, R.drawable.img_guitare_4 };
        } else if (mainImg == R.drawable.img_lampe) {
            photos = new int[] { R.drawable.img_lampe_1, R.drawable.img_lampe_2, R.drawable.img_lampe_3, R.drawable.img_lampe_4 };
        } else if (mainImg == R.drawable.img_veste) {
            photos = new int[] { R.drawable.img_veste_1, R.drawable.img_veste_2, R.drawable.img_veste_3, R.drawable.img_veste_4 };
        } else if (mainImg == R.drawable.img_casque) {
            photos = new int[] { R.drawable.img_casque_1, R.drawable.img_casque_2, R.drawable.img_casque_3, R.drawable.img_casque_4 };
        } else {
            photos = new int[] { mainImg, mainImg, mainImg, mainImg };
        }

        TextView txtPhotoCount = findViewById(R.id.txtPhotoCount);
        txtPhotoCount.setText("1/4");
        imgProduct.setImageResource(photos[0]);

        slideRunnable = new Runnable() {
            @Override
            public void run() {
                currentPhotoIndex = (currentPhotoIndex + 1) % photos.length;
                animatePhotoTransition(imgProduct, txtPhotoCount, photos);
                slideHandler.postDelayed(this, 3500);
            }
        };
        slideHandler.postDelayed(slideRunnable, 3500);

        imgProduct.setOnClickListener(v -> {
            slideHandler.removeCallbacks(slideRunnable);
            currentPhotoIndex = (currentPhotoIndex + 1) % photos.length;
            animatePhotoTransition(imgProduct, txtPhotoCount, photos);
            slideHandler.postDelayed(slideRunnable, 3500);
        });

        ((TextView) findViewById(R.id.txtTitle)).setText(title);
        ((TextView) findViewById(R.id.txtPrice)).setText(Format.price(price));
        ((TextView) findViewById(R.id.txtCategory)).setText(category);
        ((TextView) findViewById(R.id.txtCondition)).setText(condition);
        ((TextView) findViewById(R.id.txtNegotiable)).setText(
                product.negotiable ? R.string.yes : R.string.no);
        ((TextView) findViewById(R.id.txtSellerTable)).setText(product.seller);
        ((TextView) findViewById(R.id.txtDescription)).setText(description);
        ((TextView) findViewById(R.id.txtSellerName)).setText(product.seller);
        ((TextView) findViewById(R.id.txtSellerSince)).setText(
                getString(R.string.detail_member_since, product.sellerSince));

        updateFavoriteIcon();
        btnFavoriteTop.setOnClickListener(v -> toggleFavorite());
        btnContact.setOnClickListener(v -> openContact());
    }

    private void toggleFavorite() {
        boolean added = DataStore.get().toggleFavorite(product.id);
        updateFavoriteIcon();
        Toast.makeText(this, added ? R.string.added_favorite : R.string.removed_favorite,
                Toast.LENGTH_SHORT).show();
    }

    private void updateFavoriteIcon() {
        boolean fav = DataStore.get().isFavorite(product.id);
        btnFavoriteTop.setImageResource(fav ? R.drawable.ic_favorite : R.drawable.ic_favorite_border);
        if (optionsMenu != null) {
            optionsMenu.findItem(R.id.action_toggle_favorite).setTitle(
                    fav ? R.string.menu_remove_favorite : R.string.menu_add_favorite);
        }
    }

    private void openContact() {
        Intent intent = new Intent(this, ContactSellerActivity.class);
        intent.putExtra("title", product.title);
        intent.putExtra("price", product.price);
        intent.putExtra("seller", product.seller);
        contactLauncher.launch(intent);
    }

    private void animatePhotoTransition(ImageView imgView, TextView txtCount, int[] photos) {
        imgView.animate().alpha(0f).setDuration(250).withEndAction(() -> {
            imgView.setImageResource(photos[currentPhotoIndex]);
            txtCount.setText((currentPhotoIndex + 1) + "/4");
            imgView.animate().alpha(1f).setDuration(250).start();
        }).start();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (slideHandler != null && slideRunnable != null) {
            slideHandler.removeCallbacks(slideRunnable);
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_detail, menu);
        optionsMenu = menu;
        updateFavoriteIcon();
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_toggle_favorite) {
            toggleFavorite();
            return true;
        } else if (id == R.id.action_contact) {
            openContact();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
