package ahuntsic.edu.projet_entrainement;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class ActivityExercices extends BaseActivity {
    public static final String EXTRA_EXERCICES_ID = "ahuntsic.edu.projet_entrainement.EXERCICES_ID";
    private int categorieId;
    private ListAdapter adapter;
    private ListView listView;

    private Cursor cursor;
    private SQLiteDatabase db;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_exercies);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        listView = findViewById(R.id.listExercices);

        Intent intent = getIntent();
        categorieId = intent.getIntExtra(MainActivity.EXTRA_CATEGORIE_ID, 1);

        db = (new DatabaseHelper(this)).getWritableDatabase();

        afficher();

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Cursor cursorSelected = (Cursor) adapter.getItem(position);
                startExerciceDetailsActivity(cursorSelected.getInt(cursorSelected.getColumnIndexOrThrow("_id")));
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        afficher();
    }

    private void startExerciceDetailsActivity(int id){
        Intent intent = new Intent(this, ActivityExerciceDetails.class);
        intent.putExtra(EXTRA_EXERCICES_ID, id);
        startActivity(intent);
    }

    private void afficher(){
        cursor = db.rawQuery("SELECT * FROM exercices as exercice WHERE categorie_fk_id = ?",
                new String[]{String.valueOf(categorieId)});
        adapter = new SimpleCursorAdapter(
                this,
                R.layout.view_exercice,
                cursor,
                new String[] {"Exercice","Description","image"},
                new int[] {R.id.exercice,R.id.description,R.id.exerciceImg});
        listView.setAdapter(adapter);
    }
}
