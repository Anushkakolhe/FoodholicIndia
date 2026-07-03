package com.example.foodaholicindia;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

import java.util.regex.Pattern;

public class Login extends AppCompatActivity {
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


 Button button3;
 TextView signup;
 FirebaseAuth firebaseAuth;
 TextInputLayout emaili,passwordi;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        emaili=findViewById(R.id.textinputlayout);
        passwordi=findViewById(R.id.textinputlayout2);
        button3=findViewById(R.id.button3);
        signup=findViewById(R.id.signup);
        firebaseAuth=FirebaseAuth.getInstance();
        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                validateEmail();
                validatePassword();
                if((validateEmail() ==true) &&(validatePassword()==true)) {
                    if(!emaili.getEditText().getText().toString().isEmpty()&&!passwordi.getEditText().getText().toString().isEmpty())
                    {
                        firebaseAuth.signInWithEmailAndPassword(emaili.getEditText() .getText().toString(),passwordi.getEditText().getText().toString()).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                            @Override
                            public void onComplete(@NonNull Task<AuthResult> task) {
                                if(task.isSuccessful())
                                {
                                    Toast.makeText(Login.this, "Registered Successfully!", Toast.LENGTH_SHORT).show();
                                    Intent intent=new Intent(Login.this, homepage.class);
                                    startActivity(intent);
                                }
                                else {
                                    Toast.makeText(Login.this, "Pleas check Email and Password", Toast.LENGTH_SHORT).show();
                                }
                            }
                        });
                    }
                    else
                    {
                        Toast.makeText(Login.this, "All Fields Are Required", Toast.LENGTH_SHORT).show();
                    }

                }
                else {
                    Toast.makeText(Login.this, "Please enter correct data", Toast.LENGTH_SHORT).show();
                }

            }
        });
        signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Login.this,register.class);
                startActivity(intent);
            }
        });
    }
    private boolean validateEmail(){
        String emailInput=emaili.getEditText().getText().toString().trim();
        if(emailInput.isEmpty())
        {
            emaili.setError("Field can't be empty");
            return  false;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(emailInput).matches()) {
            emaili.setError("Please enter valid email address!");
            return  false;
        }
        else
        {
            emaili.setError(null);
            return true;
        }
    }
    private boolean validatePassword(){
        String password=passwordi.getEditText().getText().toString().trim();
        if(password.isEmpty())
        {
            passwordi.setError("Field can't be empty");
            return false;
        } else if (!password_pattern.matcher(password).matches()) {
            passwordi.setError("Password too Weak");
            return false;
        }else
        {
            passwordi.setError(null);
            passwordi.setErrorEnabled(false);
            return true;
        }
    }
    @Override
    public void onBackPressed() {
        Intent a=new Intent(Intent.ACTION_MAIN);
        a.addCategory(Intent.CATEGORY_HOME);
        a.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(a);
    }
}