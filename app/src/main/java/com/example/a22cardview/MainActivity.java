package com.example.a22cardview;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    /*
    Declarar instancias globales
     */
    private RecyclerView recycler;
    private RecyclerView.Adapter adapter;
    private RecyclerView.LayoutManager lManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializar Animes
        List<Warhammer> items = new ArrayList<>();

        items.add(new Warhammer(R.drawable.sororitas, "Sororitas", 230));
        items.add(new Warhammer(R.drawable.necrones, "Necrones", 456));
        items.add(new Warhammer(R.drawable.loboespacial, "Lobos Espaciales", 342));
        items.add(new Warhammer(R.drawable.mcaos, "Marines del Caos", 645));
        items.add(new Warhammer(R.drawable.drukhari, "Drukhari", 459));

        // Obtener el Recycler
        recycler = (RecyclerView) findViewById(R.id.reciclador);
        recycler.setHasFixedSize(true);

        // Usar un administrador para LinearLayout
        lManager = new LinearLayoutManager(this);
        recycler.setLayoutManager(lManager);

        // Crear un nuevo adaptador
        adapter = new WarhammerAdapter(items);
        recycler.setAdapter(adapter);
    }
}
