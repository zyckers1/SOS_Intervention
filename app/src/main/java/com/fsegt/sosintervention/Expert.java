package com.fsegt.sosintervention;

/**
 * ١. Classe représentant un expert/intervenant
 */
public class Expert {

    // ١. Attributs (Types corrigés selon l'énoncé : double et String)
    private String nom;
    private String specialite;
    private double tarifHoraire;
    private String telephone; // String obligatoire pour le +216 et les 0 au début
    private String email;
    private double latitude;
    private double longitude;
    private boolean estDisponible;
    private int iconeResId;

    // ٢. Constructeur avec validation des données
    public Expert(String nom, String specialite, double tarifHoraire,
                  String telephone, String email,
                  double latitude, double longitude,
                  boolean estDisponible, int iconeResId) {

        // ١. Validation : on empêche de créer un expert sans nom
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom de l'expert ne peut pas être vide !");
        }

        // ٢. Validation : on empêche un tarif négatif
        if (tarifHoraire < 0) {
            throw new IllegalArgumentException("Le tarif horaire ne peut pas être négatif !");
        }

        // ٣. Assignations des valeurs si tout est valide
        this.nom = nom;
        this.specialite = specialite;
        this.tarifHoraire = tarifHoraire;
        this.telephone = telephone;
        this.email = email;
        this.latitude = latitude;
        this.longitude = longitude;
        this.estDisponible = estDisponible;
        this.iconeResId = iconeResId;
    }

    // ٣. Getters et Setters (à générer ou écrire manuellement)
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }
    public double getTarifHoraire() { return tarifHoraire; }
    public void setTarifHoraire(double tarifHoraire) { this.tarifHoraire = tarifHoraire; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
    public boolean isEstDisponible() { return estDisponible; }
    public void setEstDisponible(boolean estDisponible) { this.estDisponible = estDisponible; }
    public int getIconeResId() { return iconeResId; }
    public void setIconeResId(int iconeResId) { this.iconeResId = iconeResId; }

}




