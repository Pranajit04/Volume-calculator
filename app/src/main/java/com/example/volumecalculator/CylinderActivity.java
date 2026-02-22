package com.example.volumecalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CylinderActivity extends AppCompatActivity {
    TextView textView_title;
    TextView textView_result;
    EditText editText_radius;
    EditText editText_height;
    Button calculate_button;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cylinder);

        textView_title = findViewById(R.id.text_view_title);
        textView_result = findViewById(R.id.text_view_result);
        editText_radius = findViewById(R.id.edit_text_radius);
        editText_height = findViewById(R.id.edit_text_height);
        calculate_button = findViewById(R.id.calculate_button);

        calculate_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateVolume();
            }

            private void calculateVolume() {
                double radius = Double.parseDouble(editText_radius.getText().toString());
                double height = Double.parseDouble(editText_height.getText().toString());
                double volume = Math.PI * Math.pow(radius, 2) * height;
                textView_result.setText("Volume: " + volume + " cubic units");
            }
        });
    }
}
