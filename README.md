# ReUse – Intelligent Second-Hand Marketplace (TP 1 – Développement Mobile)

Projet Android Studio (**Empty Views Activity · Java · XML**), `minSdk 26`, `compileSdk 34`.
Les interfaces reprennent le design du PDF « Interfaces de l'application ReUse », avec un thème **indigo / orange**
et un nouveau logo : deux flèches de recyclage autour d'une étiquette de prix (*seconde vie + vente d'occasion*).

## Ouvrir et générer l'APK

1. Android Studio → **Open** → dossier `ReUse` (laisser la synchronisation Gradle se terminer).
2. **Run ▶** pour tester, ou **Build > Build Bundle(s) / APK(s) > Build APK(s)** pour le fichier APK à rendre.
3. Compte de démonstration : `user@reuse.ma` / `123456` (ou créer un compte via « Créer un compte »).

## Activités (10) – conformes à la fiche de conception

[LoginActivity](app/src/main/java/com/example/reuse/ui/LoginActivity.java) · [RegisterActivity](app/src/main/java/com/example/reuse/ui/RegisterActivity.java) · [HomeActivity](app/src/main/java/com/example/reuse/ui/HomeActivity.java) · [ProductDetailActivity](app/src/main/java/com/example/reuse/ui/ProductDetailActivity.java) · [AddProductActivity](app/src/main/java/com/example/reuse/ui/AddProductActivity.java) · [PriceEstimatorActivity](app/src/main/java/com/example/reuse/ui/PriceEstimatorActivity.java) · [FavoritesActivity](app/src/main/java/com/example/reuse/ui/FavoritesActivity.java) · [ContactSellerActivity](app/src/main/java/com/example/reuse/ui/ContactSellerActivity.java) · [MyListingsActivity](app/src/main/java/com/example/reuse/ui/MyListingsActivity.java) · [ProfileActivity](app/src/main/java/com/example/reuse/ui/ProfileActivity.java)
(+ [`BaseActivity`](app/src/main/java/com/example/reuse/ui/BaseActivity.java) pour le bouton retour). Parcours et `putExtra` identiques à la fiche (userName, id/titre/prix/état/catégorie/description, `suggestedPrice` via `setResult`, etc.).

## Couverture des exigences du TP

| Exigence | Où |
| --- | --- |
| Composants (TextView, EditText, Button, ImageView, RadioButton, CheckBox, Spinner) | AddProduct, Login, Home… |
| Conteneurs LinearLayout / ConstraintLayout / FrameLayout / TableLayout | Linear : partout · Constraint : `activity_login` · Frame : `activity_product_detail` · Table : `activity_product_detail`, `activity_profile` |
| Données fictives + ListView/Spinner + ArrayAdapter, sélection, actualisation | [`DataStore`](app/src/main/java/com/example/reuse/data/DataStore.java), [`ProductAdapter`](app/src/main/java/com/example/reuse/adapter/ProductAdapter.java) (Home, Favoris, Mes annonces) – `notifyDataSetChanged()` |
| Intent + putExtra/getStringExtra, boutons retour | Toutes les activités |
| strings.xml / colors.xml / drawable / shape / thème | `res/values`, `res/drawable` (`bg_*.xml`), `Theme.ReUse` |
| ActionBar + Options Menu (≥ 2 actions) | [`menu_home.xml`](app/src/main/res/menu/menu_home.xml) (Vendre, Favoris, Mes annonces, Profil, À propos) |
| PopupMenu | [`MyListingsActivity`](app/src/main/java/com/example/reuse/ui/MyListingsActivity.java) (Modifier / Vendue / Supprimer) |
| AlertDialog | Suppression d'annonce, déconnexion, À propos |
| DatePickerDialog + TimePickerDialog | [`ContactSellerActivity`](app/src/main/java/com/example/reuse/ui/ContactSellerActivity.java) |
| Cycle de vie + rotation | [`HomeActivity`](app/src/main/java/com/example/reuse/ui/HomeActivity.java) (Logcat, filtre `ReUse-Home`) ; la recherche est conservée avec `onSaveInstanceState` |

## Répartition finale des tâches

| Membre | Activités et responsabilités | Fichiers principaux (Java / XML) |
| --- | --- | --- |
| **BAHADDOU Idar** | LoginActivity, RegisterActivity, direction artistique, BaseActivity, User et thèmes | `LoginActivity`, `RegisterActivity`, `BaseActivity`, `User`, `activity_login`, `activity_register`, `colors`, `styles`, `themes` |
| **DAHANI Anas** | HomeActivity, FavoritesActivity, DataStore, ProductAdapter, Product et Categories | `HomeActivity`, `FavoritesActivity`, `DataStore`, `ProductAdapter`, `Product`, `Categories`, `activity_home`, `activity_favorites`, `item_product` |
| **AIT SAYD Saad** | ProductDetailActivity, ContactSellerActivity, BottomNav, composants UI et menus | `ProductDetailActivity`, `ContactSellerActivity`, `BottomNav`, `activity_product_detail`, `activity_contact_seller`, `view_header_logo`, `view_bottom_nav`, `menu_detail`, `menu_home` |
| **EZZAHIRI Mohamed Amine** | AddProductActivity, PriceEstimatorActivity, MyListingsActivity, ProfileActivity et Format | `AddProductActivity`, `PriceEstimatorActivity`, `MyListingsActivity`, `ProfileActivity`, `Format`, `activity_add_product`, `activity_price_estimator`, `activity_my_listings`, `activity_profile`, `menu_listing_popup` |
| **TOTAL** | **10 activités et contribution globale de l'équipe** | **38 fichiers (18 Java / 20 XML)** |

## Dossier logo/

`logo_reuse.svg/png` et `icone_application.png` (aperçus dans [logo/](logo/)). Le logo Android est le vecteur [`ic_logo.xml`](app/src/main/res/drawable/ic_logo.xml) ; l'icône du lanceur est [`ic_launcher_foreground.xml`](app/src/main/res/drawable/ic_launcher_foreground.xml) (icône adaptative).
