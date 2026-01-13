package com.example.pt6;

/**
 * Esta clase es el "POJO" (Plain Old Java Object).
 * Define qué datos tiene un equipo para que podamos manejarlos en las listas.
 */
public class Equip {
    private String nom;
    private String codi;   // Necesario para construir la URL del detalle (ej: "lakers")
    private String imatge; // URL del escudo o imagen

    public Equip(String nom, String codi, String imatge) {
        this.nom = nom;
        this.codi = codi;
        this.imatge = imatge;
    }

    // Getters: necesarios para que el Adaptador pueda leer los datos
    public String getNom() { return nom; }
    public String getCodi() { return codi; }
    public String getImatge() { return imatge; }
}