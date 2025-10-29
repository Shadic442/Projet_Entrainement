package ahuntsic.edu.projet_entrainement;

import android.content.Intent;
import android.net.Uri;
import android.view.Menu;
import android.view.MenuItem;

import androidx.appcompat.app.AppCompatActivity;

public class BaseActivity extends AppCompatActivity {


    @Override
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
    }
}
