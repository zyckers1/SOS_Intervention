package com.fsegt.sosintervention;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

// ١. Hadi écran l détails (Fiche d'intervention)
public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // ٢. Nstarg3ou les données men l Intent
        Intent intent = getIntent();
        String nom = intent.getStringExtra("MK_EXPERT_NOM");
        String specialite = intent.getStringExtra("MK_EXPERT_SPECIALITE");
        double tarif = intent.getDoubleExtra("MK_EXPERT_TARIF", 0);
        String telephone = intent.getStringExtra("MK_EXPERT_TELEPHONE");
        String email = intent.getStringExtra("MK_EXPERT_EMAIL");
        double lat = intent.getDoubleExtra("MK_EXPERT_LAT", 0);
        double lng = intent.getDoubleExtra("MK_EXPERT_LONG", 0);
        boolean dispo = intent.getBooleanExtra("MK_EXPERT_DISPO", false);
        int icone = intent.getIntExtra("MK_EXPERT_ICONE", 0);
        int position = intent.getIntExtra("MK_EXPERT_POSITION", 0);
        int total = intent.getIntExtra("MK_EXPERT_TOTAL", 0);

        // ٣. Nrbtou les éléments mta3 XML
        ImageView imgIcon = findViewById(R.id.detail_img_icon);
        TextView txtNom = findViewById(R.id.detail_txt_nom);
        TextView txtSpecialite = findViewById(R.id.detail_txt_specialite);
        TextView txtRang = findViewById(R.id.detail_txt_rang);
        TextView txtDispo = findViewById(R.id.detail_txt_disponibilite);
        TextView txtTarif = findViewById(R.id.detail_txt_tarif);
        TextView txtTel = findViewById(R.id.detail_txt_telephone);
        TextView txtEmail = findViewById(R.id.detail_txt_email);
        TextView txtGps = findViewById(R.id.detail_txt_coordonnees);

        // ٤. Naffichiw les informations mta3 l expert
        imgIcon.setImageResource(icone);
        txtNom.setText(nom);
        txtSpecialite.setText(specialite);
        txtRang.setText("Intervenant n°" + (position + 1) + " sur " + total);
        txtDispo.setText(dispo ? "Disponible" : "Indisponible");
        txtTarif.setText("Tarif : " + tarif + " DT/h");
        txtTel.setText("Téléphone : " + telephone);
        txtEmail.setText("Email : " + email);
        txtGps.setText("GPS : " + lat + ", " + lng);

        // ٥. Bouton Appeler: nlaunchiw l intent implicite tel:
        Button btnAppeler = findViewById(R.id.btn_appeler);
        btnAppeler.setOnClickListener(v -> {
            Intent callIntent = new Intent(Intent.ACTION_DIAL);
            callIntent.setData(Uri.parse("tel:" + telephone));
            // ٦. Ncheckiw ken l app mawjouda (Sécurisation)
            if (callIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(callIntent);
            } else {
                Toast.makeText(this, R.string.erreur_appel, Toast.LENGTH_SHORT).show();
            }
        });

        // ٧. Bouton Localiser: nlaunchiw l intent implicite geo:
        Button btnLocaliser = findViewById(R.id.btn_localiser);
        btnLocaliser.setOnClickListener(v -> {
            Intent mapIntent = new Intent(Intent.ACTION_VIEW);
            mapIntent.setData(Uri.parse("geo:" + lat + "," + lng));
            if (mapIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(mapIntent);
            } else {
                Toast.makeText(this, R.string.erreur_localisation, Toast.LENGTH_SHORT).show();
            }
        });

        // ٨. Bouton Devis: nlaunchiw l intent implicite mailto:
        Button btnDevis = findViewById(R.id.btn_devis);
        btnDevis.setOnClickListener(v -> {
            Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
            emailIntent.setData(Uri.parse("mailto:" + email));
            emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Demande de devis - " + specialite);
            // ٩. Nprepaw l corps mta3 message m3a signature (Bdl TON_NOM_PRENOM b esmkom l kamel)
            String corps = "Bonjour,\n\nJe souhaite un devis pour vos services en tant que " + specialite + ".\n\nCordialement,\nTON_NOM_PRENOM";
            emailIntent.putExtra(Intent.EXTRA_TEXT, corps);

            if (emailIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(emailIntent);
            } else {
                Toast.makeText(this, R.string.erreur_email, Toast.LENGTH_SHORT).show();
            }
        });
    }
}