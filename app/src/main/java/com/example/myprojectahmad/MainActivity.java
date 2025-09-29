package com.example.myprojectahmad;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText etName,etLastname;
    private Button btn1;
    private TextView tvWelcaome;
    private SeekBar sekFont;
    private RadioButton rbBlack, rbWhite;
    private ImageView img;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvWelcaome = findViewById(R.id.textView);
        etName=findViewById(R.id.editTextText);
        etLastname=findViewById(R.id.editTextNumberPassword);
        btn1=findViewById(R.id.button);
        sekFont=findViewById(R.id.seekBar);
        rbWhite=findViewById(R.id.radioButtonWhite);
        rbBlack=findViewById(R.id.radioButtonBlack);
        img=findViewById(R.id.imageView);

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String newLabel="Welcome ";
                tvWelcaome.setText(newLabel);
                tvWelcaome.setTextSize(30);
                if (!(etName.getText().toString().isEmpty())&&!(etLastname.getText().toString().isEmpty())){
                    newLabel+= etName.getText().toString()+" "+etLastname.getText().toString();
                    tvWelcaome.setText(newLabel);
                }
                else{
                    Toast.makeText(MainActivity.this, "please fillin all fields", Toast.LENGTH_SHORT).show();
                }
            }
        });


        rbWhite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img.setImageResource(R.drawable.img_1);
            }
        });

        rbBlack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img.setImageResource(R.drawable.img);
            }
        });

        sekFont.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tvWelcaome.setTextSize(progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
    }
}