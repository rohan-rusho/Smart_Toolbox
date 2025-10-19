package com.toolboxpro.ultrasmart.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.toolboxpro.ultrasmart.R;
import com.toolboxpro.ultrasmart.utils.Tool;

import java.util.List;

public class ToolAdapter extends RecyclerView.Adapter<ToolAdapter.ToolViewHolder> {

    private final List<Tool> toolList;
    private final OnToolClickListener onToolClickListener;

    public interface OnToolClickListener {
        void onToolClick(Tool tool);
    }

    public ToolAdapter(List<Tool> toolList, OnToolClickListener onToolClickListener) {
        this.toolList = toolList;
        this.onToolClickListener = onToolClickListener;
    }

    @NonNull
    @Override
    public ToolViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.tool_grid_item, parent, false);
        return new ToolViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ToolViewHolder holder, int position) {
        Tool tool = toolList.get(position);
        holder.toolName.setText(tool.getName());
        holder.toolIcon.setImageResource(tool.getIcon());
        holder.itemView.setOnClickListener(v -> onToolClickListener.onToolClick(tool));
    }

    @Override
    public int getItemCount() {
        return toolList.size();
    }

    static class ToolViewHolder extends RecyclerView.ViewHolder {
        ImageView toolIcon;
        TextView toolName;

        public ToolViewHolder(@NonNull View itemView) {
            super(itemView);
            toolIcon = itemView.findViewById(R.id.tool_icon);
            toolName = itemView.findViewById(R.id.tool_name);
        }
    }
}