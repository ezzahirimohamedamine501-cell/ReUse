/* 
* Projet       : ReUse 
* Fichier      : User.java 
* Description  : Modèle de données utilisateur 
* Responsable(s) : 
*   - BAHADDOU Idar 
*/

package com.example.reuse.model;

public class User {
    public String name;
    public String email;
    public String password;
    public String city;

    public User(String name, String email, String password, String city) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.city = city;
    }
}
