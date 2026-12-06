package com.fsegt.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Switch;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

// ١. Hadi l écran l principal (Annuaire)
public class MainActivity extends AppCompatActivity {

    private ListView listView;
    private Switch switchFiltre;
    private ExpertAdapter adapter;
    private List<Expert> listeComplete;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ٢. Nrbtou les éléments mta3 XML b Java
        listView = findViewById(R.id.list_experts);
        switchFiltre = findViewById(R.id.switch_disponibles);

        // ٣. Ninitialisew l liste b 12 expert
        listeComplete = new ArrayList<>();
        initExperts();

        // ٤. Nsetiw l adaptateur l l ListView
        adapter = new ExpertAdapter(this, new ArrayList<>(listeComplete));
        listView.setAdapter(adapter);

        // ٥. Nsetiw l filtre (Switch) bach nfilteriw les disponibles
        switchFiltre.setOnCheckedChangeListener((buttonView, isChecked) -> {
            adapter.clear();
            if (isChecked) {
                for (Expert e : listeComplete) {
                    if (e.isEstDisponible()) adapter.add(e);
                }
            } else {
                adapter.addAll(listeComplete);
            }
            // ٦. Nrefreshiw l liste bla ma n3mlou instance jdida (kima y9oul énoncé)
            adapter.notifyDataSetChanged();
        });

        // ٧. Nsetiw l clic 3la sotr bach nlaunchiw DetailActivity
        listView.setOnItemClickListener((parent, view, position, id) -> {
            Expert expertClique = adapter.getItem(position);
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);

            // ٨. Npassiw les données b putExtra m3a préfixe MK_ (Maamoun Khedher)
            intent.putExtra("MK_EXPERT_NOM", expertClique.getNom());
            intent.putExtra("MK_EXPERT_SPECIALITE", expertClique.getSpecialite());
            intent.putExtra("MK_EXPERT_TARIF", expertClique.getTarifHoraire());
            intent.putExtra("MK_EXPERT_TELEPHONE", expertClique.getTelephone());
            intent.putExtra("MK_EXPERT_EMAIL", expertClique.getEmail());
            intent.putExtra("MK_EXPERT_LAT", expertClique.getLatitude());
            intent.putExtra("MK_EXPERT_LONG", expertClique.getLongitude());
            intent.putExtra("MK_EXPERT_DISPO", expertClique.isEstDisponible());
            intent.putExtra("MK_EXPERT_ICONE", expertClique.getIconeResId());
            intent.putExtra("MK_EXPERT_POSITION", position);
            intent.putExtra("MK_EXPERT_TOTAL", adapter.getCount());

            startActivity(intent);
        });
    }

    // ٩. Méthode bach nmlaw l liste b 12 expert
    private void initExperts() {
        listeComplete.add(new Expert("Ahmed Ben Ali", "Plombier", 45, "22112233", "ahmed@email.com", 36.80, 10.18, true, R.drawable.ic_launcher_foreground));
        listeComplete.add(new Expert("Sami Trabelsi", "Électricien", 60, "99887766", "sami@email.com", 36.85, 10.15, false, R.drawable.ic_launcher_foreground));
        listeComplete.add(new Expert("Mounir Fehri", "Serrurier", 55, "55443322", "mounir@email.com", 36.78, 10.20, true, R.drawable.ic_launcher_foreground));
        listeComplete.add(new Expert("Karim Saidi", "Climatisation", 70, "77665544", "karim@email.com", 36.82, 10.19, false, R.drawable.ic_launcher_foreground));
        listeComplete.add(new Expert("Tarek Jlassi", "Réparateur Café", 40, "33221100", "tarek@email.com", 36.81, 10.17, true, R.drawable.ic_launcher_foreground));
        listeComplete.add(new Expert("Youssef Gharbi", "Peintre", 35, "11223344", "youssef@email.com", 36.79, 10.21, true, R.drawable.ic_launcher_foreground));
        listeComplete.add(new Expert("Hichem Bouaziz", "Jardinier", 30, "88776655", "hichem@email.com", 36.83, 10.16, false, R.drawable.ic_launcher_foreground));
        listeComplete.add(new Expert("Nabil Khelifi", "Telecom", 65, "44556677", "nabil@email.com", 36.84, 10.14, true, R.drawable.ic_launcher_foreground));
        listeComplete.add(new Expert("Rami Mansour", "Menuisier", 50, "66778899", "rami@email.com", 36.77, 10.22, true, R.drawable.ic_launcher_foreground));
        listeComplete.add(new Expert("Firas Hamdi", "Chauffage", 55, "22334455", "firas@email.com", 36.86, 10.13, false, R.drawable.ic_launcher_foreground));
        listeComplete.add(new Expert("Amine Dridi", "Informatique", 45, "99001122", "amine@email.com", 36.80, 10.18, true, R.drawable.ic_launcher_foreground));
        listeComplete.add(new Expert("Zied Bouzid", "Électroménager", 48, "55667788", "zied@email.com", 36.81, 10.19, true, R.drawable.ic_launcher_foreground));
    }
}