/*
 * Projet : ReUse
 * Fichier : ProductAdapter.java
 * Description : Adaptateur (ArrayAdapter) d’affichage des annonces dans les ListView
 * Responsable(s) :
 * - DAHANI Anas
 */
package com.example.reuse.adapter;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.reuse.R;
import com.example.reuse.data.DataStore;
import com.example.reuse.model.Product;
import com.example.reuse.util.Categories;
import com.example.reuse.util.Format;

import java.util.List;

public class ProductAdapter extends ArrayAdapter<Product> {
    public static final int MODE_HOME = 0;
    public static final int MODE_FAVORITES = 1;
    public static final int MODE_MY_LISTINGS = 2;

    public interface ActionListener {
        void onAction(Product product, View anchor);
    }

    private final int mode;
    private ActionListener listener;
    private int lastPosition = -1;

    public ProductAdapter(@NonNull Context context, @NonNull List<Product> data, int mode) {
        super(context, 0, data);
        this.mode = mode;
    }

    public void setActionListener(ActionListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View row = convertView;
        if (row == null) {
            row = LayoutInflater.from(getContext()).inflate(R.layout.item_product, parent, false);
        }
        final Product p = getItem(position);
        if (p == null) return row;

        ImageView thumb = row.findViewById(R.id.imgThumb);
        TextView title = row.findViewById(R.id.txtTitle);
        TextView price = row.findViewById(R.id.txtPrice);
        TextView meta = row.findViewById(R.id.txtMeta);
        TextView sold = row.findViewById(R.id.txtSold);
        ImageView action = row.findViewById(R.id.btnAction);

        GradientDrawable tile = new GradientDrawable();
        tile.setColor(Categories.colorFor(p.category));
        tile.setCornerRadius(14 * getContext().getResources().getDisplayMetrics().density);
        thumb.setBackground(tile);
        thumb.setImageResource(p.imageRes != 0 ? p.imageRes : Categories.imageFor(p.category));

        title.setText(p.title);
        price.setText(Format.price(p.price));
        meta.setText(p.category + " · " + p.condition);
        sold.setVisibility(p.sold ? View.VISIBLE : View.GONE);

        if (mode == MODE_MY_LISTINGS) {
            action.setImageResource(R.drawable.ic_more_vert);
        } else {
            action.setImageResource(DataStore.get().isFavorite(p.id)
                    ? R.drawable.ic_favorite : R.drawable.ic_favorite_border);
        }
        action.setOnClickListener(v -> {
            if (listener != null) listener.onAction(p, v);
        });
        return row;
    }
}
