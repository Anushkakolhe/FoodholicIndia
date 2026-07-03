package com.example.foodaholicindia;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;

public class Adapter2 extends FirebaseRecyclerAdapter<User2,Adapter2.MyViewHolder> {

    public Adapter2(@NonNull FirebaseRecyclerOptions<User2> options) {
        super(options);
    }

    @Override
    protected void onBindViewHolder(@NonNull MyViewHolder holder, int position, @NonNull User2 model) {
        holder.textView9.setText(model.getName2());
        holder.textView10.setText(model.getQty2());
        holder.checkBox.setText("Selected ");
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.struct2,parent,false);
        return new MyViewHolder(view);
    }




    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView textView9, textView10;
        Button applyb;
        CheckBox checkBox;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            textView9=itemView.findViewById(R.id.textView9);
            textView10=itemView.findViewById(R.id.textView10);
            checkBox=itemView.findViewById(R.id.checkBox);

        }
    }
}
