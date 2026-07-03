package com.example.foodaholicindia;

import static android.graphics.Color.RED;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;


public class frag_account extends Fragment implements View.OnClickListener{

    TextView textView13,textView15,textView17;
    FirebaseAuth firebaseAuth;
    FirebaseUser currentuser;
    EditText editTextText2,editTextText3,editTextText4;
    Button button4;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view= inflater.inflate(R.layout.fragment_frag_account, container, false);
        editTextText2=view.findViewById(R.id.editTextText2);
        editTextText3=view.findViewById(R.id.editTextText3);
        editTextText4=view.findViewById(R.id.editTextText4);
        button4=view.findViewById(R.id.button4);
        button4.setOnClickListener(this);

        return view;
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
//       textView13=getActivity().findViewById(R.id.textView13);
//       textView15=getActivity().findViewById(R.id.textView15);
//       textView17=getActivity().findViewById(R.id.textView17);
    }

    @Override
    public void onClick(View view) {
      int viewid=view.getId();
      if(viewid==R.id.button4)
      {
          String nm=editTextText2.getText().toString().trim();
          String em=editTextText3.getText().toString().trim();
          String ps=editTextText4.getText().toString().trim();
          editTextText2.setTextColor(RED);
          editTextText3.setTextColor(RED);
          editTextText4.setTextColor(RED);

          editTextText2.setText(nm);
          editTextText3.setText(em);
          editTextText4.setText(ps);
      }
    }

    @Override
    public void onStart() {
        super.onStart();

    }
}