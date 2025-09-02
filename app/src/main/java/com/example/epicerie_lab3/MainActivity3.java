package com.example.epicerie_lab3;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.ArrayList;


public class MainActivity3 extends AppCompatActivity {
    private TextView Totalcuentaa;
    private ListView lista2;
    private ArrayList<epicerie> stock2;
    private ArrayAdapter<epicerie> adaptador2;

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuItem m4 = menu.add(Menu.NONE,Menu.FIRST+3,3,"Retourner");
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {

            case Menu.FIRST+3:
                Intent i4 = new Intent(this, MainActivity.class);
                startActivity(i4);

        }
        return super.onOptionsItemSelected(item);
    }




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main3);

        this.lista2 = (ListView) findViewById(R.id.listview2);
        this.stock2 = ProductsDB.carrito;
        this.Totalcuentaa =(TextView) findViewById(R.id.totalcuenta);



        adaptador2 = new cartAdapter(MainActivity3.this, R.layout.viewcart, stock2);
            lista2.setAdapter(adaptador2);


//--------------------------------------------------------------------------------------


    }

}