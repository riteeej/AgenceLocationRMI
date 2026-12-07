package common;

import java.io.Serializable;

public class Mecanicien implements Serializable {

    private static final long serialVersionUID = 1L;
    private int id;
    private String nom;

    public Mecanicien(int id, String nom) {
        this.id = id;
        this.nom = nom;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    @Override
    public String toString() {
        return "Mecanicien [id=" + id + ", nom=" + nom + "]";
    }
}