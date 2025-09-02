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
import java.util.List;

public class MainActivity2 extends AppCompatActivity {

    private TextView tituloact22;
    private Button btnviewc1, btncarritoo, btnvolver1;
    private ListView lista1;
    private ArrayList<epicerie> stock;
    private ArrayAdapter<epicerie> adaptador;

    //---------------------------------------------------------------------------------------
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuItem m1 = menu.add(Menu.NONE, Menu.FIRST, 0, "Beer-Wine");
        MenuItem m2 = menu.add(Menu.NONE, Menu.FIRST+1, 1, "Fish-Seafood");
        MenuItem m3 = menu.add(Menu.NONE, Menu.FIRST+2, 2, "World Cuisine");
        MenuItem m4 = menu.add(Menu.NONE,Menu.FIRST+3,3,"Retourner");
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {

            case Menu.FIRST:
                sortByCat(1);
                tituloact22.setText("Beer-Wine");
                break;

            case Menu.FIRST + 1:
                sortByCat(2);
                tituloact22.setText("Fish-Seafood");
                break;

            case Menu.FIRST + 2:
                sortByCat(3);
                tituloact22.setText("World Cuisine");
                break;
            case Menu.FIRST+3:
                Intent i4 = new Intent(this, MainActivity.class);
                startActivity(i4);

        }
        return super.onOptionsItemSelected(item);
    }
    //-----------------------------------------------------------------------------------------
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        this.btncarritoo = (Button) findViewById(R.id.btncarrito);
        this.lista1 = (ListView) findViewById(R.id.listView);
        this.tituloact22 =(TextView)findViewById(R.id.tituloact2);

        this.stock = new ArrayList<>();

        adaptador = new epicerieAdapater(MainActivity2.this, R.layout.viewcateg, stock);
        lista1.setAdapter(adaptador);
        //--------------------------------------




        Bundle b = getIntent().getExtras();

            int categoryId = b.getInt("categoryId");
            String categoryName = b.getString("categoryName");
            tituloact22.setText(categoryName);
            sortByCat(categoryId);


//-------------------------------------------------------------------------



        btncarritoo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(MainActivity2.this,MainActivity3.class);
                startActivity(i);
            }
        });

    }

    private void sortByCat(int x) {
        stock.clear();

        for (epicerie p : ProductsDB.stock1) {
            if (p.getId() == x) {
                stock.add(p);
            }
        }
        adaptador.notifyDataSetChanged();
    }


}