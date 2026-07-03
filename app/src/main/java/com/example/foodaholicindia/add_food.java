package com.example.foodaholicindia;

import static com.example.foodaholicindia.notify.CHANNEL_1_ID;

import android.app.DatePickerDialog;
import android.app.Notification;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

import java.util.Calendar;

public class add_food extends AppCompatActivity {
    Button add, display;
    TextInputEditText name, qty, date;
    ImageView imagload;
    FirebaseDatabase mDatabase;
    FirebaseStorage mStorage;
    DatabaseReference mRef;
    private static final int Gallary_code = 1;
    Uri imageUrl = null;
    ProgressDialog progressDialog;
    DatePickerDialog pickerDiaglog;

    private NotificationManagerCompat notificationManager;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_food);
        add = findViewById(R.id.add);
        //  display=findViewById(R.id.display);
        imagload = findViewById(R.id.imagload);
        name = findViewById(R.id.name);
        qty = findViewById(R.id.qty);
        date = findViewById(R.id.date);
        mDatabase = FirebaseDatabase.getInstance();
        mRef = mDatabase.getReference().child("FOOD");
        mStorage = FirebaseStorage.getInstance();
        progressDialog = new ProgressDialog(this);


        notificationManager = NotificationManagerCompat.from(this);

        date.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Calendar c = Calendar.getInstance();
                int year = c.get(Calendar.YEAR);
                int month = c.get(Calendar.MONTH);
                int day = c.get(Calendar.DAY_OF_MONTH);

                pickerDiaglog = new DatePickerDialog(add_food.this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker datePicker, int i, int i1, int i2) {
                        date.setText(i2 + "/" + (i1 + 1) + "/" + i);
                    }
                }, year, month, day);
                pickerDiaglog.show();
            }
        });

        imagload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
                intent.setType("image/*");
                startActivityForResult(intent, Gallary_code);
            }
        });
    }

    public void sendOnChannel1(View v) {
        String nm = name.getText().toString();
        String dt = date.getText().toString();
        Notification notification = new NotificationCompat.Builder(this, CHANNEL_1_ID)
                .setSmallIcon(R.drawable.baseline_account_circle_24)
                .setContentTitle("Food: "+nm)
                .setContentText("Expiry Date: " + dt)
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
        notificationManager.notify(1, notification);
        }




    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode==Gallary_code&&requestCode==RESULT_OK)
        {
            imageUrl=data.getData();
            imagload.setImageURI(imageUrl);
        }
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                String dn=name.getText().toString();
                String dq=qty.getText().toString();
                String dd=date.getText().toString();

                final String image=imageUrl !=null ? imageUrl.toString():null;

                if(!(dn.isEmpty() && dq.isEmpty() && dd.isEmpty() && image.isEmpty()))
                {
                    progressDialog.setTitle("Uploading...");
                    progressDialog.show();
                    Uri uri=data.getData();
                    StorageReference filepath=mStorage.getReference().child("imagePost").child(uri.getLastPathSegment());
                    filepath.putFile(uri).addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
                        @Override
                        public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                            Task<Uri> downloadurl=taskSnapshot.getStorage().getDownloadUrl().addOnCompleteListener(new OnCompleteListener<Uri>() {
                                @Override
                                public void onComplete(@NonNull Task<Uri> task) {
                                    DatabaseReference newpost=mRef.push();
                                    newpost.child("name").setValue(dn);
                                    newpost.child("quantity").setValue(dq);
                                    newpost.child("date").setValue(dd);
                                    newpost.child("image").setValue(task.getResult().toString());
                                    progressDialog.dismiss();
                                    Intent intent=new Intent(getApplication(), frag_list.class);
                                    startActivity(intent);
                                }
                            });
                        }
                    });
                }
                sendOnChannel1(view);


//                Intent intent = new Intent(add_food.this, frag_list.class);
//                startActivity(intent);
            }




        });
    }



}