/* 
* Projet       : ReUse 
* Fichier      : Product.java 
* Description  : Modèle de données article 
* Responsable(s) : 
*   - DAHANI Anas 
*/


package com.example.reuse.model;

public class Product {
    public final int id;
    public String title;
    public double price;
    public String condition;
    public String category;
    public String description;
    public String seller;
    public String sellerSince;
    public boolean negotiable;
    public boolean sold;
    public int imageRes;

    public Product(int id, String title, double price, String condition, String category,
                   String description, String seller, String sellerSince, boolean negotiable, int imageRes) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.condition = condition;
        this.category = category;
        this.description = description;
        this.seller = seller;
        this.sellerSince = sellerSince;
        this.negotiable = negotiable;
        this.sold = false;
        this.imageRes = imageRes;
    }

    public Product(int id, String title, double price, String condition, String category,
                   String description, String seller, String sellerSince, boolean negotiable) {
        this(id, title, price, condition, category, description, seller, sellerSince, negotiable, 0);
    }
}
