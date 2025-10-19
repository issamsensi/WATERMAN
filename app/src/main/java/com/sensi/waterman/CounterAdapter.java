package com.sensi.waterman;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CounterAdapter extends RecyclerView.Adapter<CounterAdapter.ViewHolder> {

    private List<Counter> counterList;

    private Context context;

    public CounterAdapter(Context context, List<Counter> counterList) {
        this.context = context;
        this.counterList = counterList;
    }


    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNumber, tvOwner, tvConsumation;

        public ViewHolder(View view) {
            super(view);
            tvNumber = view.findViewById(R.id.number);
            tvOwner = view.findViewById(R.id.owner);
            tvConsumation = view.findViewById(R.id.consumation);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adad, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Counter counter = counterList.get(position);
        holder.tvNumber.setText("الرقم: " + counter.getNumber());
        holder.tvOwner.setText("المالك: " + counter.getOwner());
        holder.tvConsumation.setText("الاستهلاك: " + counter.getConsumation());
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailActivity.class);
            intent.putExtra("number", counter.getNumber());
            intent.putExtra("owner", counter.getOwner());
            intent.putExtra("consumation", counter.getConsumation());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return counterList.size();
    }
}