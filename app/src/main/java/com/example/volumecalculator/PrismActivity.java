package com.example.volumecalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class PrismActivity extends AppCompatActivity {
    TextView textView_title;
    TextView textView_result;
    EditText editText_base_area;
    EditText editText_height;
    Button calculate_button;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_prism);

        textView_title = findViewById(R.id.text_view_title);
        textView_result = findViewById(R.id.text_view_result);
        editText_base_area = findViewById(R.id.edit_text_base_area);
        editText_height = findViewById(R.id.edit_text_height);
        calculate_button = findViewById(R.id.calculate_button);

        calculate_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateVolume();
            }

            private void calculateVolume() {
                double baseArea = Double.parseDouble(editText_base_area.getText().toString());
                double height = Double.parseDouble(editText_height.getText().toString());
                double volume = baseArea * height;
                textView_result.setText("Volume: " + volume + " cubic units");
            }
        });
    }
}
