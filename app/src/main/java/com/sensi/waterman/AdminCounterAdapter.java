package com.sensi.waterman;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AdminCounterAdapter extends RecyclerView.Adapter<AdminCounterAdapter.ViewHolder> {

    private List<Counter> counterList;

    private Context context;
    DatabaseHelper db;

    public AdminCounterAdapter(Context context, List<Counter> counterList, DatabaseHelper db) {
        this.context = context;
        this.counterList = counterList;
        this.db = db;
    }


    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNumber, tvOwner, location;
        Button delete;

        public ViewHolder(View view) {
            super(view);
            tvNumber = view.findViewById(R.id.text_number);
            tvOwner = view.findViewById(R.id.text_owner);
            location = view.findViewById(R.id.text_location);
            delete = view.findViewById(R.id.btn_delete);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.counter_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Counter counter = counterList.get(position);
        holder.tvNumber.setText("الرقم: " + counter.getNumber());
        holder.tvOwner.setText("المالك: " + counter.getOwner());
        holder.location.setText("الاستهلاك: " + counter.getConsumation());
        holder.delete.setOnClickListener(v -> {
            if (db.deleteCounter(counter.getNumber())){
                Toast.makeText(context, "تم الحذف", Toast.LENGTH_SHORT).show();
                counterList.remove(position);
                notifyItemRemoved(position);
            }else {
                Toast.makeText(context, "حدث خطا ما", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return counterList.size();
    }
}
