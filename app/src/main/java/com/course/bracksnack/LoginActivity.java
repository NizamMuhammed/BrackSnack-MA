package com.course.bracksnack;
import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    DBHelper dbHelper;
    Button btnLogin;
    EditText etUsername,etPwd;
    TextView tvReg;
    Button infoBtn;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        dbHelper=new DBHelper(this);
        etUsername=findViewById(R.id.etUsername);
        etPwd=findViewById(R.id.etPassword);
        btnLogin=findViewById(R.id.btnLogin);
        btnLogin.setBackgroundColor(getResources().getColor(R.color.bgMain));
        tvReg=findViewById(R.id.registerLink);
        infoBtn=findViewById(R.id.infobtn);
        infoBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this, NutritionInfoActivity.class);
                startActivity(intent);
            }
        });
        tvReg.setPaintFlags(tvReg.getPaintFlags() | Paint.UNDERLINE_TEXT_FLAG);
        tvReg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
                startActivity(intent);
            }
        });
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = etUsername.getText().toString();
                String password = etPwd.getText().toString();

                if (username.equals("admin@gmail.com") && password.equals("admin")) {
                    // Redirect to admin activity
                    Intent intent = new Intent(LoginActivity.this, AdminManage.class); // Replace with your admin activity class
                    startActivity(intent);
                    Toast.makeText(LoginActivity.this, "logged in as Admin", Toast.LENGTH_SHORT).show();
                } else {
                    boolean isLoggedId = dbHelper.checkUser(username, password);
                    if (isLoggedId) {
                        // Redirect to correct activity for regular users
                        Intent intent = new Intent(LoginActivity.this,ProductListActivity.class); // Replace with your main user activity class
                        startActivity(intent);
                        Toast.makeText(LoginActivity.this, "Logging in", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(LoginActivity.this, "Login Failed", Toast.LENGTH_LONG).show();
                    }
                }
            }
        });

    }
}