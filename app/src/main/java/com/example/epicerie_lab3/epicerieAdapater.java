package com.example.epicerie_lab3;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;

import java.util.List;

import java.util.ArrayList;

public class epicerieAdapater extends ArrayAdapter<epicerie> {

    private Context ctx;
    private int viewcat; //layout viewcat
    private ArrayList<epicerie>stock2;


    public epicerieAdapater(Context ctx, int viewcat, @NonNull List<epicerie>objects) {
        super(ctx,viewcat,objects);
        this.ctx=ctx;
        this.viewcat = viewcat;
        this.stock2= new ArrayList<epicerie>();
        stock2 =(ArrayList<epicerie>)objects;
    }
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        epicerie epicerietemp = stock2.get(position);



            LayoutInflater inflater = LayoutInflater.from(ctx);
            convertView = inflater.inflate(viewcat, parent, false);
            //si este booleano es falso puedo clickear dentro de la listview


      //----------------------------------------------------------------------------------
        ImageView image = convertView.findViewById(R.id.imagevcatg);
        TextView nom = convertView.findViewById(R.id.editTextcat);
        TextView prix = convertView.findViewById(R.id.textpreciocat);
        Button add =convertView.findViewById(R.id.btnaddmenu1);


        nom.setText("Nom: "+epicerietemp.getNombre()+"Descripcion:"+epicerietemp.getCategoria());
        prix.setText("Precio: "+"$"+epicerietemp.getPrecio());
        image.setImageResource(epicerietemp.getImg());


        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ProductsDB.carrito.add(epicerietemp);
                Toast.makeText(ctx, "Produit ajouté", Toast.LENGTH_SHORT).show();
                // aqui estoy añadiendo solo desde el adapter del boton
            }
        });

        return convertView;


}}


