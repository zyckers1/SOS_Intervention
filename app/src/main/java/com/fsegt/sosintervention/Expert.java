package com.fsegt.sosintervention;

// ١. Hadi l classe li tmthl l expert (Expert)
// ٢. Fiha kol l infos (Attributs) li n7tajuhom l l expert
public class Expert {

    // ١. Ndeclarew les 9 attributs
    private String nom;
    private String specialite;
    private double tarifHoraire;
    private String telephone;
    private String email;
    private double latitude;
    private double longitude;
    private boolean estDisponible;
    private int iconeResId;

    // ٢. Constructeur: ninitialisew les attributs
    public Expert(String nom, String specialite, double tarifHoraire, String telephone, String email, double latitude, double longitude, boolean estDisponible, int iconeResId) {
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

    // ٣. Getters: bach nraj3ou l valeur mta3 kol attribut
    public String getNom() { return nom; }
    public String getSpecialite() { return specialite; }
    public double getTarifHoraire() { return tarifHoraire; }
    public String getTelephone() { return telephone; }
    public String getEmail() { return email; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public boolean isEstDisponible() { return estDisponible; }
    public int getIconeResId() { return iconeResId; }
}