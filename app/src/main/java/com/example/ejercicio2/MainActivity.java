package com.example.ejercicio2;

import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private static final int REQUEST_ADD_EDIT = 1;
    private HobbyDbHelper dbHelper;
    private HobbyAdapter adapter;
    private List<Hobby> hobbyList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dbHelper = new HobbyDbHelper(this);
        RecyclerView recyclerView = findViewById(R.id.recyclerViewHobbies);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new HobbyAdapter(hobbyList, new HobbyAdapter.OnItemClickListener() {
            @Override
            public void onEditClick(Hobby hobby) {
                Intent intent = new Intent(MainActivity.this, AddEditHobbyActivity.class);
                intent.putExtra("hobbyId", hobby.getId());
                startActivityForResult(intent, REQUEST_ADD_EDIT);
            }
            @Override
            public void onDeleteClick(Hobby hobby) {
                confirmarEliminar(hobby);
            }
        });
        recyclerView.setAdapter(adapter);

        findViewById(R.id.buttonAgregar).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddEditHobbyActivity.class);
                startActivityForResult(intent, REQUEST_ADD_EDIT);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarHobbies();
    }

    private void cargarHobbies() {
        hobbyList.clear();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(HobbyDbHelper.TABLE_HOBBIES, null, null, null, null, null, null);
        while (cursor.moveToNext()) {
            long id = cursor.getLong(cursor.getColumnIndexOrThrow(HobbyDbHelper.COLUMN_ID));
            String nombre = cursor.getString(cursor.getColumnIndexOrThrow(HobbyDbHelper.COLUMN_NOMBRE));
            String dificultad = cursor.getString(cursor.getColumnIndexOrThrow(HobbyDbHelper.COLUMN_DIFICULTAD));
            hobbyList.add(new Hobby(id, nombre, dificultad));
        }
        cursor.close();
        adapter.setHobbies(hobbyList);
    }

    private void confirmarEliminar(Hobby hobby) {
        new AlertDialog.Builder(this)
            .setTitle("Eliminar pasatiempo")
            .setMessage("¿Estás seguro de que deseas eliminar este pasatiempo?")
            .setPositiveButton("Eliminar", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    eliminarHobby(hobby.getId());
                }
            })
            .setNegativeButton("Cancelar", null)
            .show();
    }

    private void eliminarHobby(long id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete(HobbyDbHelper.TABLE_HOBBIES, HobbyDbHelper.COLUMN_ID + "=?", new String[]{String.valueOf(id)});
        Toast.makeText(this, "Pasatiempo eliminado", Toast.LENGTH_SHORT).show();
        cargarHobbies();
    }
}
