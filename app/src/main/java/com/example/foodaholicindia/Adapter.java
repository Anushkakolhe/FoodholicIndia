package com.example.foodaholicindia;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.squareup.picasso.Picasso;

public class Adapter extends FirebaseRecyclerAdapter<User,Adapter.MyViewHolder> {
    public Adapter(@NonNull FirebaseRecyclerOptions<User> options) {
        super(options);
    }

//    Context context;
//    List<User> studentMdList;


    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.struct,parent,false);
        return new MyViewHolder(view);
    }



    @Override
    protected void onBindViewHolder(@NonNull MyViewHolder holder, int position, @NonNull User model) {
//        User user1=studentMdList.get(position);
        holder.textname.setText("Food: "+model.getName());
        holder.textqty.setText("Quantity: "+model.getQuantity());
        holder.textdate.setText("Expiry Date: "+model.getDate());
        String imageuri=null;
        imageuri=model.getImage();
        Picasso.get().load(imageuri).into(holder.img);
                holder.img.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        AppCompatActivity activity=(AppCompatActivity) view.getContext();
                        activity.getSupportFragmentManager().beginTransaction().replace(R.id.fragment,new Food_details(model.getName(),model.getQuantity(),model.getDate(),model.getImage())).addToBackStack(null).commit();
                    }
                });
    }

//    @Override
//    public int getItemCount() {
//        return studentMdList.size();
//    }


    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView textname, textqty, textdate,  textmarque1;
        Button applyb;
        ImageView img;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            textname=itemView.findViewById(R.id.textname);
            textdate=itemView.findViewById(R.id.textdate);
            textqty=itemView.findViewById(R.id.textqty);
            img=itemView.findViewById(R.id.imag);
        }
    }
}
