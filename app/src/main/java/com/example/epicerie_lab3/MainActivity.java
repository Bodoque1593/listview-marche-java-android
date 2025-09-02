package com.example.epicerie_lab3;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


donnes();

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) { //generador
        MenuItem m1 = menu.add(Menu.NONE,Menu.FIRST,0,"Beer-Wine");
        MenuItem m2 = menu.add(Menu.NONE,Menu.FIRST+1,1,"Fish-Seafood");
        MenuItem m3 = menu.add(Menu.NONE,Menu.FIRST+2,2,"World Cuisine");

        return true;
    }



    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {


        switch (item.getItemId()){

            case Menu.FIRST:
                Intent i = new Intent(this, MainActivity2.class);
                i.putExtra("categoryId", 1);
                i.putExtra("categoryName", "Beer-Wine");
                startActivity(i);
                break;

            case Menu.FIRST+1:
                Intent i2 = new Intent(this, MainActivity2.class);
                i2.putExtra("categoryId", 2);
                i2.putExtra("categoryName", "Fish-Seafood");
                startActivity(i2);
                break;

            case Menu.FIRST+2:
                Intent i3 = new Intent(this, MainActivity2.class);
                i3.putExtra("categoryId", 3);
                i3.putExtra("categoryName", "World Cuisine");
                startActivity(i3);
                break;

        }
        return super.onOptionsItemSelected(item);
    }
    private void donnes() {
        epicerie beer1 = new epicerie(1,"Larger Beer","710ml-can",3.99,"Beer-Wine",R.drawable.beerandwine1_jpg);
        epicerie beer2 = new epicerie(1,"Strong Larger Beer,ribbon","12x355ml-cans",18.99,"Beer-Wine",R.drawable.beerandwine2_jpg);
        epicerie beer3 = new epicerie(1,"Strong Larger Beer","710ml-can",3.99,"Beer-Wine",R.drawable.beerandwine3_jpg);
        epicerie beer4 = new epicerie(1,"French White Wine Sauvignon Blanc","750ml",15.49,"Beer-Wine",R.drawable.beerandwine4_jpg);
        epicerie fish1 = new epicerie(2,"Pacific Salmon Pie","585gr",10.99,"Fish-Seafood",R.drawable.seafood1_jpg);
        epicerie fish2 = new epicerie(2,"Frozen Shell-On","340gr",7.50,"Fish-Seafood",R.drawable.seafood2_jpg);
        epicerie fish3 = new epicerie(2,"Frozen Scallop Medallion","1 un",1.79,"Fish-Seafood",R.drawable.seafood3_jpg);
        epicerie fish4 = new epicerie(2,"Sliced Smoked Steelhead","85gr",9.99,"Fish-Seafood",R.drawable.seafood4_jpg);
        epicerie world1 = new epicerie(3,"7' Whole Wheat Tortillas","10 un",4.19,"World Cuisine",R.drawable.worlddeli1_jpg);
        epicerie world2 = new epicerie(3,"Taco Seasoning Mix","Varietes",6.25,"World Cuisine",R.drawable.worlddeli2_jpg);
        epicerie world3 = new epicerie(3,"Tortilla Chips","300gr",4.99,"World Cuisine",R.drawable.worlddeli3_jpg);
        epicerie world4 = new epicerie(3,"Chili Seasoning Mix","24gr",6.25,"World Cuisine",R.drawable.worlddeli4_jpg);

        ProductsDB.stock1.add(beer1);
        ProductsDB.stock1.add(beer2);
        ProductsDB.stock1.add(beer3);
        ProductsDB.stock1.add(beer4);
        ProductsDB.stock1.add(fish1);
        ProductsDB.stock1.add(fish2);
        ProductsDB.stock1.add(fish3);
        ProductsDB.stock1.add(fish4);
        ProductsDB.stock1.add(world1);
        ProductsDB.stock1.add(world2);
        ProductsDB.stock1.add(world3);
        ProductsDB.stock1.add(world4);


    }

}