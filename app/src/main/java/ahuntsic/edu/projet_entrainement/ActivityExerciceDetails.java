package ahuntsic.edu.projet_entrainement;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;

public class ActivityExerciceDetails extends BaseActivity {

    private Cursor cursor;
    private SQLiteDatabase db;

    private int exericeId;
    private TextView titre;
    private ImageView img;
    private TextView intro;
    private TextView muscleCible;
    private TextView execution;
    private TextView respiraton;
    private TextView securite;
    private TextView variantes;

    private WebView webExercice;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exercice_details);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        titre = findViewById(R.id.detailsNom);
        img = findViewById(R.id.DetailsImg);
        intro = findViewById(R.id.detailsIntro);
        muscleCible = findViewById(R.id.details_muscleCible_text);
        execution = findViewById(R.id.details_execution_text);
        respiraton = findViewById(R.id.details_respiration_text);
        securite = findViewById(R.id.details_securite_text);
        variantes = findViewById(R.id.details_variantes_text);


        webExercice = findViewById(R.id.webExercice);

        Intent intent = getIntent();
        exericeId = intent.getIntExtra(ActivityExercices.EXTRA_EXERCICES_ID, 0);

        db = (new DatabaseHelper(this)).getWritableDatabase();

        afficher();

        /*String videoUrl = "https://www.youtube.com/watch?v=ZLRBO5wiPwM";
        videoExercice.setVideoPath(videoUrl);
        videoExercice.start();*/
        /*// Uri object to refer the
        // resource from the videoUrl
        Uri uri = Uri.parse(videoUrl);

        // sets the resource from the
        // videoUrl to the videoView
        videoExercice.setVideoURI(uri);

        // creating object of
        // media controller class
        MediaController mediaController = new MediaController(this);

        // sets the anchor view
        // anchor view for the videoView
        mediaController.setAnchorView(videoExercice);

        // sets the media player to the videoView
        mediaController.setMediaPlayer(videoExercice);

        // sets the media controller to the videoView
        videoExercice.setMediaController(mediaController);

        // starts the video
        //videoExercice.start();
        videoExercice.setOnPreparedListener(mediaPlayer -> videoExercice.start());

        /*String urlTest = "<iframe width=\"560\" height=\"315\"" +
                " src=\"https://www.youtube.com/embed/ZLRBO5wiPwM\" " +
                "title=\"YouTube video player\" frameborder=\"0\" allow=\"accelerometer;" +
                " autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture\" " +
                "allowfullscreen></iframe>";*/
    }

    private void afficher (){
        cursor = db.rawQuery("SELECT * FROM exercices as exercice WHERE categorie_fk_id = ?",
                new String[]{String.valueOf(exericeId)});

        if (cursor.getCount() == 1) {
            cursor.moveToFirst();
            titre.setText(cursor.getString(cursor.getColumnIndexOrThrow("Exercice")));
            img.setImageDrawable(getResources().getDrawable(cursor.getInt(cursor.getColumnIndexOrThrow("image"))));
            //intro.setText(cursor.getString(cursor.getColumnIndexOrThrow("Description")));
        }

        cursor = db.rawQuery("SELECT * FROM exercices_details as detail WHERE exercices_fk_id = ?",
                new String[]{String.valueOf(exericeId)});

        if (cursor.getCount() == 1) {
            cursor.moveToFirst();
            intro.setText(cursor.getString(cursor.getColumnIndexOrThrow("intro")));
            muscleCible.setText(cursor.getString(cursor.getColumnIndexOrThrow("Muscles_cible")));
            execution.setText(cursor.getString(cursor.getColumnIndexOrThrow("Execution_de_exercice")));



            webExercice.getSettings().setJavaScriptEnabled(true);
            webExercice.getSettings().setPluginState(WebSettings.PluginState.ON);
            webExercice.loadUrl(cursor.getString(cursor.getColumnIndexOrThrow("video")));
            webExercice.setWebChromeClient(new WebChromeClient());

            //test.setText( "https://www.youtube.com/watch?v=zUk1BiL6Ajc%22");

            respiraton.setText(cursor.getString(cursor.getColumnIndexOrThrow("Respiration")));
            securite.setText(cursor.getString(cursor.getColumnIndexOrThrow("Consignes_de_securite")));
            variantes.setText(cursor.getString(cursor.getColumnIndexOrThrow("Variantes")));

        }
    }

    /*Uri uri = Uri.parse(cursor.getString(cursor.getColumnIndexOrThrow("video")));
            //videoExercice.setVideoPath(cursor.getString(cursor.getColumnIndexOrThrow("video")));
            videoExercice.setVideoURI(uri);
            videoExercice.start();*/
}
