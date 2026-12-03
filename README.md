# ReUse – Intelligent Second-Hand Marketplace (TP 1 – Développement Mobile)

Projet Android Studio (**Empty Views Activity · Java · XML**), `minSdk 26`, `compileSdk 34`.
Les interfaces reprennent le design du PDF « Interfaces de l'application ReUse », avec un thème **indigo / orange**
et un nouveau logo : deux flèches de recyclage autour d'une étiquette de prix (*seconde vie + vente d'occasion*).

## Ouvrir et générer l'APK
1. Android Studio → **Open** → dossier `ReUse` (laisser la synchronisation Gradle se terminer).
2. **Run ▶** pour tester, ou **Build > Build Bundle(s) / APK(s) > Build APK(s)** pour le fichier APK à rendre.
3. Compte de démonstration : `amine@reuse.ma` / `123456` (ou créer un compte via « Créer un compte »).

## Activités (10) – conformes à la fiche de conception
Login · Register · Home · ProductDetail · AddProduct · PriceEstimator · Favorites · ContactSeller · MyListings · Profile
(+ `BaseActivity` pour le bouton retour). Parcours et `putExtra` identiques à la fiche (userName, id/titre/prix/état/catégorie/description,
`suggestedPrice` via `setResult`, etc.).

## Couverture des exigences du TP
| Exigence | Où |
|---|---|
| Composants (TextView, EditText, Button, ImageView, RadioButton, CheckBox, Spinner) | AddProduct, Login, Home… |
| Conteneurs LinearLayout / ConstraintLayout / FrameLayout / TableLayout | Linear : partout · Constraint : `activity_login` · Frame : `activity_product_detail` · Table : `activity_product_detail`, `activity_profile` |
| Données fictives + ListView/Spinner + ArrayAdapter, sélection, actualisation | `DataStore`, `ProductAdapter` (Home, Favoris, Mes annonces) – `notifyDataSetChanged()` |
| Intent + putExtra/getStringExtra, boutons retour | toutes les activités |
| strings.xml / colors.xml / drawable / shape / thème | `res/values`, `res/drawable` (`bg_*.xml`), `Theme.ReUse` |
| ActionBar + Options Menu (≥ 2 actions) | `menu_home.xml` (Vendre, Favoris, Mes annonces, Profil, À propos) |
| PopupMenu | `MyListingsActivity` (Modifier / Vendue / Supprimer) |
| AlertDialog | suppression d'annonce, déconnexion, À propos |
| DatePickerDialog + TimePickerDialog | `ContactSellerActivity` |
| Cycle de vie + rotation | `HomeActivity` (Logcat, filtre `ReUse-Home`) ; la recherche est conservée avec `onSaveInstanceState` |

## En-têtes « Responsable(s) »
Chaque fichier Java/XML porte l'en-tête demandé. Répartition proposée (à ajuster si besoin) :
- **BAHADDOU Idar** : Login, Register, modèle User
- **DAHANI Anas** : Home, DataStore, ProductAdapter, BottomNav, Product
- **AIT SAYD Saad** : ProductDetail, Favorites, ContactSeller
- **EZZAHIRI Mohamed Amine** : AddProduct, PriceEstimator, MyListings, Profile, ressources (thème, logo, couleurs, strings)

## Dossier `logo/`
`logo_reuse.svg/png` et `icone_application.png` (aperçus). Le logo Android est le vecteur `res/drawable/ic_logo.xml` ;
l'icône du lanceur est `ic_launcher_foreground.xml` (icône adaptative).
