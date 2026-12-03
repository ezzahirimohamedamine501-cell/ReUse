/*
 * Projet : ReUse
 * Fichier : DataStore.java
 * Description : Données fictives en mémoire (utilisateurs, annonces, favoris)
 * Responsable(s) :
 * - DAHANI Anas
 * - BAHADDOU Idar
 */
package com.example.reuse.data;

import com.example.reuse.R;
import com.example.reuse.model.Product;
import com.example.reuse.model.User;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Données fictives de l'application (TP1). Elles sont conservées en mémoire :
 * la base de données sera intégrée dans une étape ultérieure du projet.
 */
public class DataStore {
    private static DataStore instance;

    public final List<Product> products = new ArrayList<>();
    public final List<User> users = new ArrayList<>();
    public final Set<Integer> favoriteIds = new LinkedHashSet<>();
    public User currentUser;
    private int nextId = 100;

    public static synchronized DataStore get() {
        if (instance == null) instance = new DataStore();
        return instance;
    }

    private DataStore() {
        users.add(new User("Amine", "amine@reuse.ma", "123456", "Marrakech"));
        users.add(new User("Camille D.", "camille@reuse.ma", "123456", "Casablanca"));

        products.add(new Product(1, "Fauteuil vintage", 80, "Bon état", "Maison",
                "Fauteuil des années 70, tissu épais, très confortable. Parfait pour un coin lecture.",
                "Camille D.", "2022", true, R.drawable.img_fauteuil));
        products.add(new Product(2, "Baskets cuir", 45, "Très bon état", "Mode",
                "Baskets en cuir blanc pointure 42, portées quelques fois seulement.",
                "Yassine B.", "2023", false, R.drawable.img_baskets));
        products.add(new Product(3, "Lot de livres", 20, "Bon état", "Livres",
                "Lot de 12 romans en français, idéal pour les vacances.",
                "Salma R.", "2021", true, R.drawable.img_livres));
        products.add(new Product(4, "Appareil photo", 120, "Bon état", "High-tech",
                "Appareil photo reflex avec objectif 18-55 mm, chargeur et sacoche inclus.",
                "Omar K.", "2022", true, R.drawable.img_camera));
        products.add(new Product(5, "Ours en peluche", 12, "Bon état", "Jouets",
                "Adorable ours en peluche, très doux. Parfait pour faire plaisir ou décorer une chambre.",
                "Camille D.", "2022", false, R.drawable.img_peluche));
        products.add(new Product(6, "Vélo de ville", 150, "Bon état", "Sports",
                "Vélo de ville 6 vitesses, freins révisés, panier avant offert.",
                "Hind M.", "2020", true, R.drawable.img_velo));
        products.add(new Product(7, "Guitare classique", 90, "Très bon état", "Loisirs",
                "Guitare classique 4/4 avec housse. Cordes neuves.",
                "Yassine B.", "2023", true, R.drawable.img_guitare));
        products.add(new Product(8, "Lampe de bureau", 15, "Très bon état", "Maison",
                "Lampe LED orientable, deux niveaux de luminosité.",
                "Amine", "2024", false, R.drawable.img_lampe));
        products.add(new Product(9, "Veste en jean", 25, "Bon état", "Mode",
                "Veste en jean taille M, coupe droite.",
                "Amine", "2024", true, R.drawable.img_veste));
        products.add(new Product(10, "Casque audio", 60, "Neuf", "High-tech",
                "Casque audio sans fil, jamais utilisé, dans sa boîte d'origine.",
                "Amine", "2024", true, R.drawable.img_casque));

        favoriteIds.add(1);
        favoriteIds.add(5);
    }

    public int nextId() { return nextId++; }

    public User authenticate(String email, String password) {
        for (User u : users) {
            if (u.email.equalsIgnoreCase(email) && u.password.equals(password)) return u;
        }
        return null;
    }

    public boolean emailExists(String email) {
        for (User u : users) {
            if (u.email.equalsIgnoreCase(email)) return true;
        }
        return false;
    }

    public Product findById(int id) {
        for (Product p : products) {
            if (p.id == id) return p;
        }
        return null;
    }

    public List<Product> search(String category, String query, String allLabel) {
        List<Product> result = new ArrayList<>();
        String q = query == null ? "" : query.trim().toLowerCase(Locale.getDefault());
        for (Product p : products) {
            if (p.sold) continue;
            boolean okCat = category == null || category.equals(allLabel) || category.isEmpty()
                    || p.category.equals(category);
            boolean okQuery = q.isEmpty()
                    || p.title.toLowerCase(Locale.getDefault()).contains(q)
                    || p.description.toLowerCase(Locale.getDefault()).contains(q);
            if (okCat && okQuery) result.add(p);
        }
        return result;
    }

    public List<Product> getFavorites() {
        List<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (favoriteIds.contains(p.id)) result.add(p);
        }
        return result;
    }

    public List<Product> getBySeller(String seller) {
        List<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.seller.equals(seller)) result.add(p);
        }
        return result;
    }

    public boolean isFavorite(int id) { return favoriteIds.contains(id); }

    /** @return true si l'article est maintenant dans les favoris. */
    public boolean toggleFavorite(int id) {
        if (favoriteIds.contains(id)) {
            favoriteIds.remove(id);
            return false;
        }
        favoriteIds.add(id);
        return true;
    }

    public void remove(Product p) {
        products.remove(p);
        favoriteIds.remove(p.id);
    }

    public void renameSeller(String oldName, String newName) {
        for (Product p : products) {
            if (p.seller.equals(oldName)) p.seller = newName;
        }
    }
}
