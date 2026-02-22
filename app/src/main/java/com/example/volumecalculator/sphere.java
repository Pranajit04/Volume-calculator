package com.example.volumecalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class sphere extends AppCompatActivity {
    TextView textView_s;
    TextView textView_result;
    EditText editText_s;
    Button calculate_button;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sphere);

        textView_s = findViewById(R.id.text_view1);
        textView_result = findViewById(R.id.text_view2);
        editText_s = findViewById(R.id.edit_text_sphere);
        calculate_button = findViewById(R.id.calculate_button);

        calculate_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateVolume();
            }

            private void calculateVolume() {
                double radius = Double.parseDouble(editText_s.getText().toString());
                double volume = (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
                textView_result.setText("Volume: " + volume + " cubic units");
            }
        });
    }
}