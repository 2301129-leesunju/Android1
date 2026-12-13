package com.example.project;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class RecyclerViewHolder extends RecyclerView.ViewHolder {
    public ImageView previewImage;
    public TextView outputLabel;

    public RecyclerViewHolder(@NonNull View itemView)

    {
        super(itemView);
        this.previewImage = itemView.findViewById(R.id.imageView);
        this.outputLabel = itemView.findViewById(R.id.textView);
    }
}
