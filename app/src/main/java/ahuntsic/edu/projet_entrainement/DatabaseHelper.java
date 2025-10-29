package ahuntsic.edu.projet_entrainement;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "workout_directory";


    public DatabaseHelper(Context context){
        super(context, DATABASE_NAME, null, 19);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        //Création des tables
        String sql = "CREATE TABLE IF NOT EXISTS categorie (" +
                "_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nom TEXT," +
                "image INTEGER,"+
                "exerciceId INTEGER)";
        db.execSQL(sql);

        String sql1 = "CREATE TABLE IF NOT EXISTS exercices (" +
                "_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "categorie_fk_id INTEGER,"+
                "Exercice TEXT,"+
                "Description TEXT,"+
                "image INTEGER,"+
                "FOREIGN KEY (categorie_fk_id) REFERENCES categorie(_id))";
        db.execSQL(sql1);

        String sql2 = "CREATE TABLE IF NOT EXISTS exercices_details (" +
                "_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "exercices_fk_id INTEGER,"+
                //"nom TEXT,"+
                //"image INTEGER,"+
                "intro TEXT,"+
                "Muscles_cible TEXT,"+
                "Execution_de_exercice TEXT,"+
                "video TEXT,"+
                "Respiration TEXT,"+
                "Consignes_de_securite TEXT,"+
                "Variantes TEXT,"+
                "FOREIGN KEY (exercices_fk_id) REFERENCES exercices(_id))";
        db.execSQL(sql2);

        //Initialisation de la table categorie
        ContentValues values = new ContentValues();

        values.put("nom","Biceps");
        values.put("image",R.drawable.categorie_biceps);
        //values.put("exerciceId","0");
        db.insert("categorie", null, values);

        values.put("nom","abdominaux");
        values.put("image",R.drawable.categorie_abdominaux);
        db.insert("categorie", null, values);

        values.put("nom","Dos");
        values.put("image",R.drawable.categorie_dos);
        db.insert("categorie", null, values);

        values.put("nom","mollets");
        values.put("image",R.drawable.categorie_mollets);
        db.insert("categorie", null, values);

        values.clear();

        //Initialisation de la table exercices
        values.put("Exercice", "Curl barre");

        String desc = "Cet exercice sollicite et développe les biceps. Le curl est l’exercice " +
                "d’isolation de base pour les biceps et est généralement" +
                " réalisé debout, avec une barre droite ou coudée…";

        values.put("Description", desc);
        values.put("image",R.drawable.categorie_biceps_exercie_curl_barre);
        values.put("categorie_fk_id",1);
        db.insert("exercices", null, values);

        values.put("Exercice", "Crunch au sol");

        desc = "Le crunch est l'exercice de base très efficace pour muscler les abdominaux et" +
                " raffermir la taille. Encore faut-il bien le réaliser ! Tous nos conseils" +
                " pour faire des crunchs parfaits…";

        values.put("Description", desc);
        values.put("image",R.drawable.categorie_abdominaux);
        values.put("categorie_fk_id",2);
        db.insert("exercices", null, values);

        values.put("Exercice", "Tirage poitrine");

        desc = "Le tirage poitrine est un exercice sur machine qui peut remplacer les tractions " +
                "au poids du corps. Très utile pour les débutants et ceux qui ne peuvent soulever" +
                " leur propre poids, il permet de nombreuses variantes…";

        values.put("Description", desc);
        values.put("image",R.drawable.categorie_dos_exercie_tiragedevant);
        values.put("categorie_fk_id",3);
        db.insert("exercices", null, values);

        values.put("Exercice", "Mollets debout");

        desc = "Cet exercice renforce les mollets, plus particulièrement les jumeaux," +
                " les deux boules tout au-dessus. Les mollets effectués debout est l'exercice" +
                " de base pour bien renforcer ces muscles…";

        values.put("Description", desc);
        values.put("image",R.drawable.categorie_mollets);
        values.put("categorie_fk_id",4);
        db.insert("exercices", null, values);

        values.clear();

        //Initialisation de la table exercices_details
        //values.put("nom", "Curl barre");
        //values.put("image", R.drawable.categorie_biceps_exercie_curl_barre);
        String intro ="Cet exercice de musculation sollicite et développe les biceps. Le curl barre est" +
                " l’exercice d’isolation de base pour les biceps.";
        values.put("intro", intro);
        String cible = "Le biceps brachial, courte et longue portion, le brachial antérieur " +
                "et le long supinateur.";
        values.put("Muscles_cible", cible);

        String execution  ="En position de départ debout, le dos immobile et droit," +
                " les genoux fléchis ou une jambe avancée pour éviter de tricher en s'aidant " +
                "de l'élan et les coudes prés du corps. Monter et descendre la barre sans à-coups. " +
                "Vous pouvez varier l'écartement des mains en utilisant une prise large, " +
                "moyenne ou serrée.";

        values.put("Execution_de_exercice", execution);
        values.put("video", "https://www.youtube.com/embed/ZLRBO5wiPwM");

                //"https://www.youtube.com/watch?v=ZLRBO5wiPwM"
        String respiration = "Inspirez au début du mouvement quand les bras sont tendus, et soufflez " +
                "lors de la flexion";

        values.put("Respiration", respiration);

        String securite = "Sur cet exercice, on constate souvent que les pratiquants trichent et s’aident" +
                " de l’élan en se penchant en avant et en donnant une impulsion avec le bas du dos. Ensuite," +
                " ils avancent les coudes vers l’avant en s’aidant de l'avant de l'épaule (deltoïde antérieur) et" +
                " du haut des pectoraux. En réalisant l'exercice de cette façon, le biceps n’est pas sollicité sur toute" +
                " l’amplitude et le recrutement des fibres n’est pas maximum. La stimulation musculaire et donc " +
                "le développement seront lésés.\n" +
                "Pour une bonne forme d’exécution, gardez les bras collés contre les flancs et perpendiculaires au sol.\n" +
                "Pour éviter l’élan, gardez le dos immobile et droit, les genoux fléchis ou avancez une" +
                " jambe pour stabiliser le corps. Il est aussi possible de réaliser l'exercice de façon encore plus stricte," +
                " en maintenant le dos contre un mur. Cela évite de tricher et c'est d'ailleurs de " +
                "cette façon qu'il est exécuté lors de compétitions de curls à la barre.";

        values.put("Consignes_de_securite", securite);

        String variantes ="Le curl barre peut être réalisé à la poulie basse en utilisant une barre droite," +
                " une barre coudée dite \"EZ\" ou encore avec la corde.\n" +
                "Il est possible, à la barre droite, de toucher plus ou moins intensément un des deux faisceaux du biceps brachial." +
                " La position de départ est classique, prise en supination (comme sur la vidéo plus haut)," +
                " paumes des mains face au visage et genoux légèrement fléchis.\n" +
                "\n" +
                "- Si l'on veut porter le travail sur la longue portion du biceps brachial (à l'extérieur du bras)," +
                " il faut prendre une prise serrée.\n" +
                "- Si l'on veut porter le travail sur la courte portion, il faut prendre une prise large.\n" +
                "\n" +
                "La prise en pronation de la barre (prise inverse), comme la prise marteau d'ailleurs (semi-pronation)," +
                " fait porter une partie de l'effort sur le long supinateur, un muscle qui traverse tout" +
                " l'avant-bras et rejoint l'humérus. Les muscles de l'avant-bras, les extenseurs du poignet," +
                " sont aussi mis à rude épreuve.\n" +
                "Dans les deux cas, le brachial antérieur sera sollicité par ces exercices ;" +
                " le biceps brachial également, mais moins.";

        values.put("Variantes", variantes);
        values.put("exercices_fk_id", 1);
        db.insert("exercices_details", null, values);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS categorie");
        db.execSQL("DROP TABLE IF EXISTS exercices");
        db.execSQL("DROP TABLE IF EXISTS exercices_details");
        onCreate(db);
    }
}
