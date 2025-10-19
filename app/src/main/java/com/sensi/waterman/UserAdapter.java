package com.sensi.waterman;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {

    Context context;
    List<User> users;
    DatabaseHelper db;

    public UserAdapter(Context context, List<User> users, DatabaseHelper db) {
        this.context = context;
        this.users = users;
        this.db = db;
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.user, parent, false);
        return new UserViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
        User user = users.get(position);

        holder.editUsername.setText(user.getUsername());
        holder.editPassword.setText(user.getPassword());


        holder.btnSave.setOnClickListener(v -> {
            String newUsername = holder.editUsername.getText().toString();
            String newPassword = holder.editPassword.getText().toString();

            if (db.updateUser(user.getId(), newUsername, newPassword)) {
                Toast.makeText(context, "تم التحديث", Toast.LENGTH_SHORT).show();
                user.setUsername(newUsername);
                user.setPassword(newPassword);
                notifyItemChanged(position);
            } else {
                Toast.makeText(context, "فشل التحديث", Toast.LENGTH_SHORT).show();
            }
        });


        holder.btnDelete.setOnClickListener(v -> {
            if (db.deleteUser(user.getId())) {
                Toast.makeText(context, "تم الحذف", Toast.LENGTH_SHORT).show();
                users.remove(position);
                notifyItemRemoved(position);
            } else {
                Toast.makeText(context, "فشل الحذف", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return users.size();
    }

    public static class UserViewHolder extends RecyclerView.ViewHolder {
        EditText editUsername, editPassword;
        Button btnSave, btnDelete;

        public UserViewHolder(@NonNull View itemView) {
            super(itemView);
            editUsername = itemView.findViewById(R.id.editUsername);
            editPassword = itemView.findViewById(R.id.editPassword);
            btnSave = itemView.findViewById(R.id.btnSave);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}

