package com.example.ejercicio2;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddEditHobbyActivity extends AppCompatActivity {
    private EditText editTextNombre;
    private Spinner spinnerDificultad;
    private Button buttonGuardar;
    private HobbyDbHelper dbHelper;
    private long hobbyId = -1;
    private static final String[] DIFICULTADES = {"Fácil", "Intermedio", "Avanzado"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_hobby);

        editTextNombre = findViewById(R.id.editTextNombre);
        spinnerDificultad = findViewById(R.id.spinnerDificultad);
        buttonGuardar = findViewById(R.id.buttonGuardar);
        dbHelper = new HobbyDbHelper(this);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, DIFICULTADES);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDificultad.setAdapter(adapter);

        if (getIntent().hasExtra("hobbyId")) {
            hobbyId = getIntent().getLongExtra("hobbyId", -1);
            cargarDatos(hobbyId);
        }

        buttonGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarHobby();
            }
        });
    }

    private void cargarDatos(long id) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(HobbyDbHelper.TABLE_HOBBIES, null, HobbyDbHelper.COLUMN_ID + "=?", new String[]{String.valueOf(id)}, null, null, null);
        if (cursor.moveToFirst()) {
            editTextNombre.setText(cursor.getString(cursor.getColumnIndexOrThrow(HobbyDbHelper.COLUMN_NOMBRE)));
            String dificultad = cursor.getString(cursor.getColumnIndexOrThrow(HobbyDbHelper.COLUMN_DIFICULTAD));
            for (int i = 0; i < DIFICULTADES.length; i++) {
                if (DIFICULTADES[i].equals(dificultad)) {
                    spinnerDificultad.setSelection(i);
                    break;
                }
            }
        }
        cursor.close();
    }

    private void guardarHobby() {
        String nombre = editTextNombre.getText().toString().trim();
        String dificultad = spinnerDificultad.getSelectedItem().toString();
        if (TextUtils.isEmpty(nombre)) {
            editTextNombre.setError("El nombre es obligatorio");
            return;
        }
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(HobbyDbHelper.COLUMN_NOMBRE, nombre);
        values.put(HobbyDbHelper.COLUMN_DIFICULTAD, dificultad);
        if (hobbyId == -1) {
            db.insert(HobbyDbHelper.TABLE_HOBBIES, null, values);
            Toast.makeText(this, "Pasatiempo agregado", Toast.LENGTH_SHORT).show();
        } else {
            db.update(HobbyDbHelper.TABLE_HOBBIES, values, HobbyDbHelper.COLUMN_ID + "=?", new String[]{String.valueOf(hobbyId)});
            Toast.makeText(this, "Pasatiempo actualizado", Toast.LENGTH_SHORT).show();
        }
        setResult(RESULT_OK);
        finish();
    }
}

