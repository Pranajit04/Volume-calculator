package com.example.volumecalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CubeActivity extends AppCompatActivity {
    TextView textView_title;
    TextView textView_result;
    EditText editText_side;
    Button calculate_button;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cube);

        textView_title = findViewById(R.id.text_view_title);
        textView_result = findViewById(R.id.text_view_result);
        editText_side = findViewById(R.id.edit_text_side);
        calculate_button = findViewById(R.id.calculate_button);

        calculate_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateVolume();
            }

            private void calculateVolume() {
                double side = Double.parseDouble(editText_side.getText().toString());
                double volume = Math.pow(side, 3);
                textView_result.setText("Volume: " + volume + " cubic units");
            }
        });
    }
}
