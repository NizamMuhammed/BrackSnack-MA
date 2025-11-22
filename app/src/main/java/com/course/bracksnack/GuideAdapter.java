package com.course.bracksnack;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class GuideAdapter extends RecyclerView.Adapter<GuideAdapter.ViewHolder> {

    private Context context;
    private List<Guide> guides;

    public GuideAdapter(Context context, List<Guide> guides) {
        this.context = context;
        this.guides = guides;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.about_guide, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Guide guide = guides.get(position);

        holder.guideTitleTextView.setText(guide.getTitle());
        holder.guideDescriptionTextView.setText(guide.getDescription());

        holder.openGuideButton.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(guide.getGuideUrl()));
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return guides.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView guideTitleTextView;
        TextView guideDescriptionTextView;
        Button openGuideButton;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            guideTitleTextView = itemView.findViewById(R.id.guideTitleTextView);
            guideDescriptionTextView = itemView.findViewById(R.id.guideDescriptionTextView);
            openGuideButton = itemView.findViewById(R.id.openGuideButton);
        }
    }
}
