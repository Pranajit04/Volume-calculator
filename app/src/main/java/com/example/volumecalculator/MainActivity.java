package com.example.volumecalculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    GridView gridView;
    ArrayList<shapes> shapes;
    MyCustomAdapter myCustomAdapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        gridView = findViewById(R.id.grid_view);
        shapes = new ArrayList<>();
        // Make sure you have valid image files named cube, cylinder, sphere, and prism in your res/drawable folder
        shapes.add(new shapes("Cube", R.drawable.cube));
        shapes.add(new shapes("Cylinder",R.drawable.cylinder));
        shapes.add(new shapes("Sphere", R.drawable.sphere));
        shapes.add(new shapes("Prism", R.drawable.prism));

        myCustomAdapter = new MyCustomAdapter(shapes,getApplicationContext());
        gridView.setAdapter(myCustomAdapter);

        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent;
                String shapeName = shapes.get(position).getName();
                switch (shapeName) {
                    case "Cube":
                        intent = new Intent(MainActivity.this, CubeActivity.class);
                        break;
                    case "Cylinder":
                        intent = new Intent(MainActivity.this, CylinderActivity.class);
                        break;
                    case "Sphere":
                        intent = new Intent(MainActivity.this, sphere.class);
                        break;
                    case "Prism":
                        intent = new Intent(MainActivity.this, PrismActivity.class);
                        break;
                    default:
                        return;
                }
                startActivity(intent);
            }
        });
    }
}
