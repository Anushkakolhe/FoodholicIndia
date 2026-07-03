package com.example.foodaholicindia;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class homepage extends AppCompatActivity {
    BottomNavigationView bottomnavi;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_homepage);
        bottomnavi=findViewById(R.id.bottomnavi);


        bottomnavi.setOnNavigationItemSelectedListener(nav_listner);
    }
    private BottomNavigationView.OnNavigationItemSelectedListener nav_listner=new BottomNavigationView.OnNavigationItemSelectedListener() {
        @Override
        public boolean onNavigationItemSelected(@NonNull MenuItem item) {
            Fragment selectedFragment=null;
            if(item.getItemId()==R.id.list)
            {
                selectedFragment= new frag_list();
            }
            else if(item.getItemId()==R.id.shopping)
            {
                selectedFragment= new frag_shopping();
            }
            else if(item.getItemId()==R.id.fav)
            {
                selectedFragment= new frag_fav();
            } else if (item.getItemId()==R.id.account) {
                selectedFragment=new frag_account();

            }


            FragmentManager fragmentManager=getSupportFragmentManager();
            FragmentTransaction transaction=fragmentManager.beginTransaction();
            transaction.replace(R.id.fragment,selectedFragment);
            transaction.addToBackStack(null);
            transaction.commit();
            return true;
        }
    };
}