package ahuntsic.edu.projet_entrainement;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;



public class ActivityAdd extends AppCompatActivity {
    private EditText nomCategorie;
    private EditText nomExercice;
    private EditText descriptionExercice;
    private Button btnSave;

    private SQLiteDatabase db;
    private Cursor cursor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);

        nomCategorie = findViewById(R.id.editNomCategorie);
        nomExercice = findViewById(R.id.editNomExercice);
        descriptionExercice = findViewById(R.id.editDescription);
        btnSave = findViewById(R.id.btnSave);
        db = (new DatabaseHelper(this)).getWritableDatabase();

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ajouter();
            }
        });
    }

    public void ajouter(){
        //boolean resultat = false;

        String nomCat = nomCategorie.getText().toString();
        String nomExer = nomExercice.getText().toString();
        String descExer = descriptionExercice.getText().toString();

        ContentValues values = new ContentValues();
        values.put("nom",nomCat);
        //values.put("image",R.drawable.categorie_biceps);
        //db.insert("categorie", null, values);

        if((db.insert("categorie", null, values))!= -1)
        {
            Toast.makeText(this, "La catégorie" + nomCat + "à été inséré", Toast.LENGTH_LONG).show();
            this.finish();
        }
        else
        {
            Toast.makeText(this,"Error...",Toast.LENGTH_LONG).show();
        }
        values.clear();

        values.put("Exercice", nomExer);
        values.put("Description", descExer);

        cursor = db.rawQuery("SELECT * FROM  categorie ORDER BY _id DESC LIMIT 1", null);
        if(cursor.moveToFirst()){
            values.put("categorie_fk_id",cursor.getInt(cursor.getColumnIndexOrThrow("_id")));
        }

        //db.insert("exercices", null, values);

        if((db.insert("exercices", null, values))!= -1)
        {
            Toast.makeText(this, "L'exerice'" + nomExer + "à été inséré", Toast.LENGTH_LONG).show();
            this.finish();
        }
        else
        {
            Toast.makeText(this,"Error...",Toast.LENGTH_LONG).show();
        }

        //this.finish();
        //return resultat;
    }
}
