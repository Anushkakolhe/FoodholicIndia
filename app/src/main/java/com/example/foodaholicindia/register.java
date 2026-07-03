package com.example.foodaholicindia;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.regex.Pattern;

public class register extends AppCompatActivity {
    private static final Pattern password_pattern=
            Pattern.compile("^" +
                    //"(?=.*[0-9])" +         //at least 1 digit
                    //"(?=.*[a-z])" +         //at least 1 lower case letter
                    //"(?=.*[A-Z])" +         //at least 1 upper case letter
                    "(?=.*[a-zA-Z])" +        //any letter
                    "(?=.*[@#$%^&+=])" +    //at least 1 special character
                    "(?=\\S+$)" +           //no white spaces
                    ".{4,}" +               //at least 4 characters
                    "$");
    Button btnRegister;
    TextView tvSignin;
    private FirebaseAuth mAuth;
    FirebaseDatabase firebaseDatabase;
    DatabaseReference reference;
    TextInputLayout textinputlayout3,textinputlayout4,textinputlayout5;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        btnRegister = findViewById(R.id.btnRegister);
        textinputlayout3 = findViewById(R.id.textinputlayout3);
        textinputlayout4 = findViewById(R.id.textinputlayout4);
        textinputlayout5 = findViewById(R.id.textinputlayout5);
        tvSignin=findViewById(R.id.tvSignin);
        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validateEmail();
                validatePassword();
                validatename();
                if((validateEmail() ==true) &&(validatePassword()==true)&&(validatename()==true)) {
                    signuphere(v);
                    Toast.makeText(register.this, "Registered Successfully!", Toast.LENGTH_SHORT).show();
                    insertData();
                    Intent intent = new Intent(register.this, homepage.class);
                    startActivity(intent);
                }
                else {
                    Toast.makeText(register.this, "Please enter correct data", Toast.LENGTH_SHORT).show();
                }
            }
        });

        tvSignin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(register.this, Login.class);
                startActivity(intent);
            }
        });

    }
    private boolean validatename(){
        String nameinput=textinputlayout3.getEditText().getText().toString().trim();
        if(nameinput.isEmpty())
        {
            textinputlayout3.setError("Field can't be empty");
            return  false;
        }
        else
        {
            textinputlayout3.setError(null);
            return true;
        }
    }
    private boolean validateEmail(){
        String emailInput=textinputlayout4.getEditText().getText().toString().trim();
        if(emailInput.isEmpty())
        {
            textinputlayout4.setError("Field can't be empty");
            return  false;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(emailInput).matches()) {
            textinputlayout4.setError("Please enter valid email address!");
            return  false;
        }
        else
        {
            textinputlayout4.setError(null);
            return true;
        }
    }
    private boolean validatePassword(){
        String password=textinputlayout5.getEditText().getText().toString().trim();
        if(password.isEmpty())
        {
            textinputlayout5.setError("Field can't be empty");
            return false;
        } else if (!password_pattern.matcher(password).matches()) {
            textinputlayout5.setError("Password too Weak");
            return false;
        }else
        {
            textinputlayout5.setError(null);
            return true;
        }
    }
    public void signuphere(View view)
    {
        String email=textinputlayout4.getEditText().getText().toString().trim();
        String password=textinputlayout5.getEditText().getText().toString().trim();
        mAuth= FirebaseAuth.getInstance();
        mAuth.createUserWithEmailAndPassword(email,password)
                .addOnCompleteListener(register.this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if(task.isSuccessful())
                        {

                            textinputlayout4.getEditText().setText("");
                            textinputlayout5.getEditText().setText("");
                            Toast.makeText(getApplicationContext(), "Registered suceessfully", Toast.LENGTH_SHORT).show();
                        }
                        else
                        {
                            textinputlayout4.getEditText().setText("");
                            textinputlayout5.getEditText().setText("");
                            Toast.makeText(getApplicationContext(), "process Error", Toast.LENGTH_SHORT).show();
                        }
                    }
                });
    }

    public void insertData()
    {
        reference= FirebaseDatabase.getInstance().getReference().child("REGISTER");
        String nm=textinputlayout3.getEditText().getText().toString();
        String em=textinputlayout4.getEditText().getText().toString();
        String pass=textinputlayout5.getEditText().getText().toString();

        User3 user3=new User3(nm,em,pass);
        reference.child(nm).setValue(user3);
    }

}