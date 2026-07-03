package com.example.foodaholicindia;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;


public class frag_shopping extends Fragment {

    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    private String mParam1;
    private String mParam2;

    DatabaseReference databaseReference;
    ArrayList<String> myArrayList=new ArrayList<>();

    FloatingActionButton floatingActionButton3;

    RecyclerView recyclerView;
    Adapter2 adapter2;
    public frag_shopping() {
    }
    public static frag_shopping newInstance(String param1, String param2) {
        frag_shopping fragment = new frag_shopping();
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
        View view= inflater.inflate(R.layout.fragment_frag_shopping, container, false);
        recyclerView=view.findViewById(R.id.rv);
        floatingActionButton3=view.findViewById(R.id.floatingActionButton3);
        floatingActionButton3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Snackbar.make(view,"Add To Item",Snackbar.LENGTH_LONG)
                        .setAction("Action",null).show();
                Intent intent=new Intent(getActivity(), shop_list.class);
                startActivity(intent);
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        FirebaseRecyclerOptions<User2> options =
                new FirebaseRecyclerOptions.Builder<User2>()
                        .setQuery(FirebaseDatabase.getInstance().getReference().child("SHOPLIST"), User2.class)
                        .build();
        adapter2=new Adapter2(options);
        recyclerView.setAdapter(adapter2);

        return view;
    }

    @Override
    public void onStart() {
        super.onStart();
        adapter2.startListening();
    }


    @Override
    public void onStop() {
        super.onStop();
        adapter2.stopListening();
    }



}