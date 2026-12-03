/*
 * Projet : ReUse
 * Fichier : BaseActivity.java
 * Description : Activité de base avec logo animé (pulsation) dans l'ActionBar et bouton retour (Up)
 * Responsable(s) :
 * - EZZAHIRI Mohamed Amine
 */
package com.example.reuse.ui;

import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import com.example.reuse.R;

/** Activité de base : barre d'action avec logo animé et bouton retour (Up). */
public abstract class BaseActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActionBar bar = getSupportActionBar();
        if (bar != null) {
            bar.setDisplayShowCustomEnabled(true);
            bar.setCustomView(R.layout.view_header_logo);
            bar.setDisplayShowTitleEnabled(false);
            View custom = bar.getCustomView();
            if (custom != null) {
                ImageView img = custom.findViewById(R.id.imgHeaderLogo);
                if (img != null) {
                    Animation anim = AnimationUtils.loadAnimation(this, R.anim.anim_logo_pulse);
                    img.startAnimation(anim);
                }
            }
        }
    }

    protected void enableUp() {
        ActionBar bar = getSupportActionBar();
        if (bar != null) bar.setDisplayHomeAsUpEnabled(true);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
