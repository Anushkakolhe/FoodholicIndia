package com.example.foodaholicindia;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.squareup.picasso.Picasso;


public class Food_details extends Fragment {


    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    String name;
    String quantity;
    String date;
    String image;

    private String mParam1;
    private String mParam2;

    public Food_details() {

    }

    public Food_details(String name,String quantity,String date,String image) {
        this.name=name;
        this.quantity=quantity;
        this.date=date;
        this.image=image;
    }


    public static Food_details newInstance(String param1, String param2) {
        Food_details fragment = new Food_details();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view= inflater.inflate(R.layout.fragment_food_details, container, false);
        ImageView imageView6=view.findViewById(R.id.imageView6);
        TextView textView6=view.findViewById(R.id.textView6);
        TextView textView7=view.findViewById(R.id.textView7);
        TextView textView8=view.findViewById(R.id.textView8);

        textView6.setText("Food Name: "+name);
        textView7.setText("Food Quantity: "+quantity);
        textView8.setText("Expiry Date: "+date);

      // Glide.with(getContext()).load(image).into(imageView6);
        Picasso.get().load(image).into(imageView6);

        return view;
    }

    public void onBackPressed()
    {
        AppCompatActivity activity=(AppCompatActivity)getContext();
        activity.getSupportFragmentManager().beginTransaction().replace(R.id.fragment,new frag_list()).addToBackStack(null).commit();

    }
}