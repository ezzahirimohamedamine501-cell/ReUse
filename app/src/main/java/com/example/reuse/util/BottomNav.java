/*
 * Projet : ReUse
 * Fichier : BottomNav.java
 * Description : Utilitaires : navigation de la barre inférieure (Explorer, Favoris, Mes annonces, Profil)
 * Responsable(s) :
 * - DAHANI Anas
 */
package com.example.reuse.util;

import android.app.Activity;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;

import com.example.reuse.R;
import com.example.reuse.ui.FavoritesActivity;
import com.example.reuse.ui.HomeActivity;
import com.example.reuse.ui.MyListingsActivity;
import com.example.reuse.ui.ProfileActivity;

public final class BottomNav {
    public static final int EXPLORE = 0;
    public static final int FAVORITES = 1;
    public static final int MY_LISTINGS = 2;
    public static final int PROFILE = 3;

    private BottomNav() { }

    /** Branche la barre de navigation inférieure et met en évidence l'onglet courant. */
    public static void setup(final Activity activity, final int selected) {
        int[] ids = {R.id.navExplore, R.id.navFavorites, R.id.navMyListings, R.id.navProfile};
        final Class<?>[] targets = {HomeActivity.class, FavoritesActivity.class,
                MyListingsActivity.class, ProfileActivity.class};

        for (int i = 0; i < ids.length; i++) {
            TextView item = activity.findViewById(ids[i]);
            int color = ContextCompat.getColor(activity,
                    i == selected ? R.color.primary : R.color.text_secondary);
            item.setTextColor(color);
            TextViewCompat.setCompoundDrawableTintList(item, ColorStateList.valueOf(color));

            final int index = i;
            item.setOnClickListener(v -> {
                if (index == selected) return;
                Intent intent = new Intent(activity, targets[index]);
                if (index == EXPLORE) {
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                }
                activity.startActivity(intent);
                if (selected != EXPLORE) activity.finish();
            });
        }
    }
}
