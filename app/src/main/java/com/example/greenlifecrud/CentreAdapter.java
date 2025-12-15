package com.example.greenlifecrud;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class CentreAdapter extends RecyclerView.Adapter<CentreAdapter.CentreViewHolder>
        implements Filterable {

    private List<Centre> centresList;
    private List<Centre> centresListFull; // For search/filter
    private OnItemClickListener listener;
    private DecimalFormat coordFormat = new DecimalFormat("#.####");

    // Interface for click events
    public interface OnItemClickListener {
        void onEditClick(Centre centre);
        void onDeleteClick(Centre centre);
        void onItemClick(Centre centre);
    }

    public CentreAdapter(List<Centre> centresList, OnItemClickListener listener) {
        this.centresList = centresList;
        this.centresListFull = new ArrayList<>(centresList);
        this.listener = listener;
    }

    @NonNull
    @Override
    public CentreViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_centre, parent, false);
        return new CentreViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull CentreViewHolder holder, int position) {
        Centre centre = centresList.get(position);

        // Set data to views
        holder.textViewNom.setText(centre.getNom());
        holder.textViewAdresse.setText(centre.getAdresse());
        holder.textViewType.setText(centre.getType());
        holder.textViewCoords.setText(
                String.format("Lat: %s, Lon: %s",
                        coordFormat.format(centre.getLatitude()),
                        coordFormat.format(centre.getLongitude()))
        );

        // Set click listeners
        holder.buttonEdit.setOnClickListener(v -> {
            if (listener != null) {
                listener.onEditClick(centre);
            }
        });

        holder.buttonDelete.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDeleteClick(centre);
            }
        });

        holder.cardView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(centre);
            }
        });
    }

    @Override
    public int getItemCount() {
        return centresList.size();
    }

    public void updateData(List<Centre> newCentres) {
        centresList.clear();
        centresList.addAll(newCentres);
        centresListFull.clear();
        centresListFull.addAll(newCentres);
        notifyDataSetChanged();
    }

    public void addCentre(Centre centre) {
        centresList.add(centre);
        centresListFull.add(centre);
        notifyItemInserted(centresList.size() - 1);
    }

    public void updateCentre(Centre centre) {
        for (int i = 0; i < centresList.size(); i++) {
            if (centresList.get(i).getId() == centre.getId()) {
                centresList.set(i, centre);
                centresListFull.set(i, centre);
                notifyItemChanged(i);
                break;
            }
        }
    }

    public void removeCentre(Centre centre) {
        for (int i = 0; i < centresList.size(); i++) {
            if (centresList.get(i).getId() == centre.getId()) {
                centresList.remove(i);
                centresListFull.remove(i);
                notifyItemRemoved(i);
                break;
            }
        }
    }

    @Override
    public Filter getFilter() {
        return centreFilter;
    }

    private Filter centreFilter = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<Centre> filteredList = new ArrayList<>();

            if (constraint == null || constraint.length() == 0) {
                filteredList.addAll(centresListFull);
            } else {
                String filterPattern = constraint.toString().toLowerCase().trim();

                for (Centre centre : centresListFull) {
                    if (centre.getNom().toLowerCase().contains(filterPattern) ||
                            centre.getAdresse().toLowerCase().contains(filterPattern) ||
                            centre.getType().toLowerCase().contains(filterPattern)) {
                        filteredList.add(centre);
                    }
                }
            }

            FilterResults results = new FilterResults();
            results.values = filteredList;
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            centresList.clear();
            centresList.addAll((List<Centre>) results.values);
            notifyDataSetChanged();
        }
    };

    static class CentreViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        TextView textViewNom, textViewAdresse, textViewType, textViewCoords;
        MaterialButton buttonEdit, buttonDelete;

        public CentreViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.cardView);
            textViewNom = itemView.findViewById(R.id.textViewNom);
            textViewAdresse = itemView.findViewById(R.id.textViewAdresse);
            textViewType = itemView.findViewById(R.id.textViewType);
            textViewCoords = itemView.findViewById(R.id.textViewCoords);
            buttonEdit = itemView.findViewById(R.id.buttonEdit);
            buttonDelete = itemView.findViewById(R.id.buttonDelete);
        }
    }
}