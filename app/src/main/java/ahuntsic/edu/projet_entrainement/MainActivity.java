package ahuntsic.edu.projet_entrainement;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;

public class MainActivity extends BaseActivity {

    public static final String EXTRA_CATEGORIE_ID = "ahuntsic.edu.projet_entrainement.CATEGORIE_ID";

    private SQLiteDatabase db;
    private Cursor cursor;
    private ListAdapter adapter;
    private ListView listView;
    private String query;

    //pour test de view
    //ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //db.delete("Exercices","_id" + "=" + "2", null);


        //pour test de view
        //imageView = findViewById(R.id.DetailsImg);
        //imageView.setImageDrawable(getResources().getDrawable(R.drawable.categorie_biceps_exercie_curl_barre));

        //imageView = findViewById(R.id.catImg);
        //imageView.setImageDrawable(getResources().getDrawable(R.drawable.intro_exercices_biceps));

        listView = findViewById(R.id.listCat);

        db = (new DatabaseHelper(this)).getWritableDatabase();

        /*String query = "SELECT * FROM categorie";
        //new String[]{"%" + "Biceps" + "%"}
        cursor = db.rawQuery(query, null);
        //if (cursor.moveToFirst()) {
            //testString = cursor.getString(cursor.getColumnIndex("nom"));
            adapter = new SimpleCursorAdapter(
                    this,
                    R.layout.view_categorie,
                    cursor,
                    new String[] {"nom","image"},
                    new int[] {R.id.catNom,R.id.catImg});
        //adapter = new CategorieAdapter(this,cursor,0);
            listView.setAdapter(adapter);*/
           // test.setText(testString);
       // }
       // cursor.close();

        afficher();

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Cursor cursorSelected = (Cursor) adapter.getItem(position);
                startCategorieActivity(cursorSelected.getInt(cursorSelected.getColumnIndexOrThrow("_id")));
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        afficher();
    }

    public void afficher(){
        query = "SELECT * FROM categorie";
        cursor = db.rawQuery(query, null);
        adapter = new SimpleCursorAdapter(
                this,
                R.layout.view_categorie,
                cursor,
                new String[] {"nom","image"},
                new int[] {R.id.catNom,R.id.catImg});
        listView.setAdapter(adapter);
    }

    private void startCategorieActivity(int id){
        Intent intent = new Intent(this, ActivityExercices.class);
        intent.putExtra(EXTRA_CATEGORIE_ID, id);
        startActivity(intent);
        //finish();
    }

    /*@Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return super.onCreateOptionsMenu(menu);
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        Intent intent;
        switch (item.getItemId()) {
            case R.id.action_contactez_nous_telephone:
                intent = new Intent(Intent.ACTION_DIAL,
                        Uri.parse("tel:5147770420"));
                startActivity(intent);
                return true;
            case R.id.action_contactez_nous_email:
                intent = new Intent(Intent.ACTION_SENDTO,
                        Uri.parse("mailto:"));
                startActivity(intent);
                return true;
            case R.id.action_ajouter:
                startAddActivity();
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }

    private void startAddActivity(){
        Intent intent = new Intent(this, ActivityAdd.class);
        startActivity(intent);
    }*/
}