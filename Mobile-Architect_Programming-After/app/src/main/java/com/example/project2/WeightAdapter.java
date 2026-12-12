package com.example.project2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.project2.api.Models;
import java.util.List;

public class WeightAdapter extends RecyclerView.Adapter<WeightAdapter.ViewHolder> {

    public interface OnDeleteClickListener {
        void onDeleteClick(int logId, int position);
    }

    private final List<Models.WeightLog> weightList;
    private final OnDeleteClickListener deleteListener;

    public WeightAdapter(List<Models.WeightLog> weightList, OnDeleteClickListener deleteListener) {
        this.weightList = weightList;
        this.deleteListener = deleteListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_weight, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Models.WeightLog item = weightList.get(position);
        holder.textWeight.setText(item.weight + " lbs");
        holder.textDate.setText(item.date);
        holder.btnDelete.setOnClickListener(v -> {
            int currentPos = holder.getAdapterPosition();
            if (currentPos != RecyclerView.NO_POSITION) {
                deleteListener.onDeleteClick(item.id, currentPos);
            }
        });
    }

    @Override
    public int getItemCount() {
        return weightList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textWeight, textDate;
        Button btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textWeight = itemView.findViewById(R.id.textWeight);
            textDate = itemView.findViewById(R.id.textDate);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}

