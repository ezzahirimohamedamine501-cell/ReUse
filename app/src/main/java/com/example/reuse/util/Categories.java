/*
 * Projet : ReUse
 * Fichier : Categories.java
 * Description : Utilitaires : icône, illustration et couleur associées à chaque catégorie
 * Responsable(s) :
 * - DAHANI Anas
 */
package com.example.reuse.util;

import android.graphics.Color;

import com.example.reuse.R;

public final class Categories {
    private Categories() { }

    public static int iconFor(String category) {
        switch (category) {
            case "Maison": return R.drawable.ic_cat_home;
            case "Mode": return R.drawable.ic_cat_fashion;
            case "Loisirs": return R.drawable.ic_cat_leisure;
            case "High-tech": return R.drawable.ic_cat_hightech;
            case "Livres": return R.drawable.ic_cat_books;
            case "Sports": return R.drawable.ic_cat_sports;
            case "Jouets": return R.drawable.ic_cat_toys;
            default: return R.drawable.ic_cat_other;
        }
    }

    public static int imageFor(String category) {
        switch (category) {
            case "Maison": return R.drawable.img_fauteuil;
            case "Mode": return R.drawable.img_baskets;
            case "Loisirs": return R.drawable.img_guitare;
            case "High-tech": return R.drawable.img_camera;
            case "Livres": return R.drawable.img_livres;
            case "Sports": return R.drawable.img_velo;
            case "Jouets": return R.drawable.img_peluche;
            default: return R.drawable.img_fauteuil;
        }
    }

    public static int colorFor(String category) {
        switch (category) {
            case "Maison": return Color.parseColor("#E0E7FF");
            case "Mode": return Color.parseColor("#FCE7F3");
            case "Loisirs": return Color.parseColor("#FEF3C7");
            case "High-tech": return Color.parseColor("#DBEAFE");
            case "Livres": return Color.parseColor("#FFEDD5");
            case "Sports": return Color.parseColor("#CFFAFE");
            case "Jouets": return Color.parseColor("#FFE4E6");
            default: return Color.parseColor("#E5E7EB");
        }
    }
}
