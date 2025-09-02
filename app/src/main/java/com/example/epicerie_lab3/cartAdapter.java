package com.example.epicerie_lab3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

public class cartAdapter extends ArrayAdapter<epicerie> {
    private Context ctx;
    private int viewcart;
    private ArrayList<epicerie> cartprodu;

    public cartAdapter (@NonNull Context ctx, int viewcart, @NonNull List<epicerie> objects) {
        super(ctx, viewcart, objects);
        this.ctx = ctx;
        this.viewcart = viewcart;
        this.cartprodu = new ArrayList<epicerie>();
        cartprodu =(ArrayList<epicerie>)objects;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {

            LayoutInflater i = LayoutInflater.from(ctx);
            convertView = i.inflate(viewcart, parent, false);


        epicerie epic = cartprodu.get(position);

        ImageView imagenv3 = convertView.findViewById(R.id.imageView3);
        TextView amountt = convertView.findViewById(R.id.textView4);
        Button btnmass = convertView.findViewById(R.id.btnmas);
        Button btnmenoss = convertView.findViewById(R.id.btnmenos);
        EditText totall = convertView.findViewById(R.id.editView5);
        Button btnborrarr = convertView.findViewById(R.id.btnborrar);

        //-------------------------------------------------------

        imagenv3.setImageResource(epic.getImg());
        amountt.setText("1"); // Inicializamos cantidad en 1
        actualizarr(amountt, totall, epic.getPrecio());

        //---------------------------------------------------
        btnmass.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int cantidad = Integer.parseInt(amountt.getText().toString());
                cantidad++;
                amountt.setText(String.valueOf(cantidad));
                actualizarr(amountt, totall, epic.getPrecio());
            }
        });

        //------------------------------------------------

        btnmenoss.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int cantidad = Integer.parseInt(amountt.getText().toString());
                if (cantidad > 1) {
                    cantidad--;
                    amountt.setText(String.valueOf(cantidad));
                    actualizarr(amountt, totall, epic.getPrecio());
                }
                else {
                    Toast.makeText(ctx, "La cantite plus que 1", Toast.LENGTH_SHORT).show();
                }
            }
        });

        //-----------------------------------------------


        btnborrarr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cartprodu.remove(position); //elminia el producto de acuerdo a la posicion
                notifyDataSetChanged();
                Toast.makeText(ctx, "Produit effacé", Toast.LENGTH_SHORT).show();
            }
        });

        return convertView;
    }


    //-------------------------------------------------
    private void actualizarr (TextView amountView, EditText totalView, double precio) {
        int cantidad = Integer.parseInt(amountView.getText().toString()); // Obtener cantidad del TextView
        double total = cantidad * precio; // Calcular total

        totalView.setText(String.format("$%.2f", total)); // Mostrar total con dos decimales
    }

}
