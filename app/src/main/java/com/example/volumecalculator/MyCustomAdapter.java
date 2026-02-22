package com.example.volumecalculator;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class MyCustomAdapter extends ArrayAdapter<shapes> {
    private ArrayList<shapes> shapes;
    Context context;

    public MyCustomAdapter( ArrayList<shapes> shapes, Context context1) {
        super(context1, R.layout.grid_view_layout,shapes);
        this.shapes = shapes;
        this.context = context1;
    }

    //view Holder : Used to cache reference to the layout within an item layout

    public static class ViewHolder {
        ImageView imageView;
        TextView textView;

    }
    //Getview : Used to create and return a view from the specific item in the grid


    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {

        //Get the shapes for current position
        shapes shapes = getItem(position);

        // Inflate shapes
        ViewHolder viewHolder;
        if (convertView == null) {
            viewHolder = new ViewHolder();
            LayoutInflater inflater = LayoutInflater.from(getContext());

            convertView = inflater.inflate(R.layout.grid_view_layout, parent, false);

            //Finding the values

            viewHolder.imageView = convertView.findViewById(R.id.image_view);
            viewHolder.textView = convertView.findViewById(R.id.text_view);

            convertView.setTag(viewHolder);



        }
        else {
            viewHolder = (ViewHolder) convertView.getTag();


        }
        //Getting the data from the modal class

        viewHolder.imageView.setImageResource(shapes.getImage());
        viewHolder.textView.setText(shapes.getName());

        return convertView;

    }


}
