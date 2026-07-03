package com.example.foodaholicindia;

import static com.example.foodaholicindia.notify.CHANNEL_2_ID;

import android.app.Notification;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;

public class shop_list extends AppCompatActivity {

    TextInputEditText tname, tqty;
    Button tadd;
    CardView cv;
    ProgressDialog progressDialog;
    FirebaseStorage mmStorage;
    DatabaseReference mmRef;
    private NotificationManagerCompat notificationManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shop_list);
        tname = findViewById(R.id.tname);
        tqty = findViewById(R.id.tqty);
        tadd = findViewById(R.id.tadd);
        cv=findViewById(R.id.cv);
        progressDialog = new ProgressDialog(this);
        notificationManager = NotificationManagerCompat.from(this);


        mmRef= FirebaseDatabase.getInstance().getReference().child("SHOPLIST");
        tadd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(shop_list.this, "Data Inserted", Toast.LENGTH_SHORT).show();
                insertData();
                sendOnChannel2(view);

                tadd.setVisibility(View.GONE);
                tname.setVisibility(View.GONE);
                tqty.setVisibility(View.GONE);
                cv.setVisibility(View.GONE);
                frag_shopping fragment= new frag_shopping();
                FragmentTransaction fragmentTransaction=getSupportFragmentManager().beginTransaction();
                fragmentTransaction.replace(R.id.container,fragment).commit();
            }
        });
    }

    private void insertData() {
        String nn=tname.getText().toString();
        String qq=tqty.getText().toString();
        User2 user2=new User2(nn,qq);
        mmRef.push().setValue(user2);

    }

    public void sendOnChannel2(View v) {
        String nm = tname.getText().toString();
        String dt = tqty.getText().toString();
        Notification notification = new NotificationCompat.Builder(this, CHANNEL_2_ID)
                .setSmallIcon(R.drawable.baseline_shopping_basket_24)
                .setContentTitle("Foodaholic India")
                .setContentText(nm+" is added to your shopping list" )
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setCategory(NotificationCompat.CATEGORY_MESSAGE).build();
        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            // TODO: Consider calling
            //    ActivityCompat#requestPermissions
            // here to request the missing permissions, and then overriding
            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
            //                                          int[] grantResults)
            // to handle the case where the user grants the permission. See the documentation
            // for ActivityCompat#requestPermissions for more details.

            //if(ActivityCompat.shouldShowRequestPermissionRationale(this,Manifest.permission.))
            return;
        }
        notificationManager.notify(2, notification);
    }

    @Override
    public void onBackPressed() {
        Intent intent=new Intent(shop_list.this, homepage.class);
        startActivity(intent);
    }
}