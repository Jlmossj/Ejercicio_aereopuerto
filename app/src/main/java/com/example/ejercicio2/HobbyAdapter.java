package com.example.ejercicio2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class HobbyAdapter extends RecyclerView.Adapter<HobbyAdapter.HobbyViewHolder> {
    public interface OnItemClickListener {
        void onEditClick(Hobby hobby);
        void onDeleteClick(Hobby hobby);
    }

    private List<Hobby> hobbies;
    private OnItemClickListener listener;

    public HobbyAdapter(List<Hobby> hobbies, OnItemClickListener listener) {
        this.hobbies = hobbies;
        this.listener = listener;
    }

    @NonNull
    @Override
    public HobbyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_hobby, parent, false);
        return new HobbyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HobbyViewHolder holder, int position) {
        Hobby hobby = hobbies.get(position);
        holder.textViewNombre.setText(hobby.getNombre());
        holder.textViewDificultad.setText(hobby.getDificultad());
        holder.buttonEdit.setOnClickListener(v -> listener.onEditClick(hobby));
        holder.buttonDelete.setOnClickListener(v -> listener.onDeleteClick(hobby));
    }

    @Override
    public int getItemCount() {
        return hobbies.size();
    }

    public void setHobbies(List<Hobby> hobbies) {
        this.hobbies = hobbies;
        notifyDataSetChanged();
    }

    static class HobbyViewHolder extends RecyclerView.ViewHolder {
        TextView textViewNombre, textViewDificultad;
        ImageButton buttonEdit, buttonDelete;
        HobbyViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewNombre = itemView.findViewById(R.id.textViewNombre);
            textViewDificultad = itemView.findViewById(R.id.textViewDificultad);
            buttonEdit = itemView.findViewById(R.id.buttonEdit);
            buttonDelete = itemView.findViewById(R.id.buttonDelete);
        }
    }
}

