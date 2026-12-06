package com.fsegt.sosintervention;

import android.content.Context;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import java.util.List;

// ١. Hadi l classe Adapter, trbt l data (Liste) b l interface (ListView)
// ٢. Lazem nheritiw men ArrayAdapter<Expert> kima y9oul l énoncé
public class ExpertAdapter extends ArrayAdapter<Expert> {
    private Context context;

    // ٣. Constructeur: npassiw l contexte w l liste
    public ExpertAdapter(@NonNull Context context, @NonNull List<Expert> expertsList) {
        super(context, 0, expertsList);
        this.context = context;
    }

    // ٤. getView(): hadi méthode ttnada kol sotr f l liste bach n3rdhuh
    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        Expert expert = getItem(position);

        // ٥. Ncheckiw ken l view mawjouda bach nrecycliw (Optimisation)
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_expert, parent, false);
        }

        // ٦. Nrbtou les éléments mta3 layout b Java
        ImageView imgIcon = convertView.findViewById(R.id.img_icon);
        TextView txtNom = convertView.findViewById(R.id.txt_nom);
        TextView txtSpecialite = convertView.findViewById(R.id.txt_specialite);
        TextView txtTarif = convertView.findViewById(R.id.txt_tarif);
        ImageView indicator = convertView.findViewById(R.id.indicator_disponibilite);

        // ٧. Naffichiw les données mta3 l expert
        imgIcon.setImageResource(expert.getIconeResId());
        txtNom.setText(expert.getNom());
        txtSpecialite.setText(expert.getSpecialite());
        txtTarif.setText(expert.getTarifHoraire() + " DT/h");

        // ٨. Nbdelou loun l indicateur (Vert ken disponible, Rouge sinon)
        if (expert.isEstDisponible()) {
            indicator.setImageResource(R.drawable.ic_launcher_foreground);
            indicator.setColorFilter(ContextCompat.getColor(context, R.color.vert_disponible));
        } else {
            indicator.setImageResource(R.drawable.ic_launcher_foreground);
            indicator.setColorFilter(ContextCompat.getColor(context, R.color.rouge_indisponible));
        }

        // ٩. Chort mta3 énoncé: ken ma 5dech disponible w sou3er > 50
        if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50) {
            convertView.setBackgroundColor(ContextCompat.getColor(context, R.color.gris_clair));
            txtTarif.setTextColor(ContextCompat.getColor(context, R.color.rouge_barre));
            txtTarif.setPaintFlags(txtTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG); // Nbarru sou3er
        } else {
            // ١٠. Sinon nrj3ou l style l 3adi
            convertView.setBackgroundColor(ContextCompat.getColor(context, R.color.blanc));
            txtTarif.setTextColor(ContextCompat.getColor(context, R.color.noir));
            txtTarif.setPaintFlags(txtTarif.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
        }

        return convertView;
    }
}