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
import com.google.firebase.database.FirebaseDatabase;


public class frag_list extends Fragment {
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    FloatingActionButton floatingActionButton;
    RecyclerView recyclerview;
    Adapter adapter;
    private String mParam1;
    private String mParam2;

    public frag_list() {
        // Required empty public constructor
    }


    // TODO: Rename and change types and number of parameters
    public static frag_list newInstance(String param1, String param2) {
        frag_list fragment = new frag_list();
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
        View view=inflater.inflate(R.layout.fragment_frag_list, container, false);
        recyclerview=(RecyclerView) view.findViewById(R.id.recycleview);
        floatingActionButton=view.findViewById(R.id.floatingActionButton);
        floatingActionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Snackbar.make(view,"Add To Item",Snackbar.LENGTH_LONG)
                        .setAction("Action",null).show();
                Intent intent=new Intent(getActivity(), add_food.class);
                startActivity(intent);
            }
        });

        recyclerview.setLayoutManager(new LinearLayoutManager(getContext()));
        FirebaseRecyclerOptions<User> options =
                new FirebaseRecyclerOptions.Builder<User>()
                        .setQuery(FirebaseDatabase.getInstance().getReference().child("FOOD"), User.class)
                        .build();
        adapter=new Adapter(options);
        recyclerview.setAdapter(adapter);
        return view;
    }




    @Override
    public void onStart() {
        super.onStart();
        adapter.startListening();
    }


    @Override
    public void onStop() {
        super.onStop();
        adapter.stopListening();
    }
}