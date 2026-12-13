package till.edu.baith3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button nutS01 = findViewById(R.id.nutS01);
        Button nutS02 = findViewById(R.id.nutS02);
        Button nutS03 = findViewById(R.id.nutS03);

        nutS01.setOnClickListener(v ->
                Toast.makeText(this, "Bạn vừa bấm " + nutS01.getText(), Toast.LENGTH_SHORT).show());
        nutS02.setOnClickListener(v ->
                Toast.makeText(this, "Bạn vừa bấm " + nutS02.getText(), Toast.LENGTH_SHORT).show());
        nutS03.setOnClickListener(v ->
                Toast.makeText(this, "Bạn vừa bấm " + nutS03.getText(), Toast.LENGTH_SHORT).show());
    }
}
