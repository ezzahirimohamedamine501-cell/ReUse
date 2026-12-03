/*
 * Projet : ReUse
 * Fichier : Format.java
 * Description : Utilitaires : formatage des prix en Dirham (DH) et sélection dans un Spinner
 * Responsable(s) :
 * - EZZAHIRI Mohamed Amine
 */
package com.example.reuse.util;

import android.widget.Adapter;
import android.widget.Spinner;

import java.util.Locale;

public final class Format {
    private Format() { }

    /** Affiche un prix : "80 DH" ou "12,50 DH". */
    public static String price(double p) {
        if (p == Math.rint(p)) {
            return String.format(Locale.FRANCE, "%d DH", (long) p);
        }
        return String.format(Locale.FRANCE, "%.2f DH", p);
    }

    /** Sélectionne dans un Spinner l'élément dont le texte est égal à "text". */
    public static void select(Spinner spinner, String text) {
        Adapter adapter = spinner.getAdapter();
        if (adapter == null || text == null) return;
        for (int i = 0; i < adapter.getCount(); i++) {
            if (text.equals(String.valueOf(adapter.getItem(i)))) {
                spinner.setSelection(i);
                return;
            }
        }
    }
}
