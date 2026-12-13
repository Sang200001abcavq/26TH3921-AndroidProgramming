package till.edu.appcng;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private enum Operation {
        ADD, SUBTRACT, MULTIPLY, DIVIDE
    }

    private EditText edtA;
    private EditText edtB;
    private EditText edtKQ;

    private final DecimalFormat resultFormat =
            new DecimalFormat("#.######", DecimalFormatSymbols.getInstance(Locale.US));

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        View mainView = findViewById(R.id.main);
        int baseLeft = mainView.getPaddingLeft();
        int baseTop = mainView.getPaddingTop();
        int baseRight = mainView.getPaddingRight();
        int baseBottom = mainView.getPaddingBottom();
        ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(
                    systemBars.left + baseLeft,
                    systemBars.top + baseTop,
                    systemBars.right + baseRight,
                    systemBars.bottom + baseBottom
            );
            return insets;
        });

        edtA = findViewById(R.id.edtA);
        edtB = findViewById(R.id.edtB);
        edtKQ = findViewById(R.id.edtKQ);

        Button btnCong = findViewById(R.id.btnCong);
        Button btnTru = findViewById(R.id.btnTru);
        Button btnNhan = findViewById(R.id.btnNhan);
        Button btnChia = findViewById(R.id.btnChia);

        btnCong.setOnClickListener(v -> calculate(Operation.ADD));
        btnTru.setOnClickListener(v -> calculate(Operation.SUBTRACT));
        btnNhan.setOnClickListener(v -> calculate(Operation.MULTIPLY));
        btnChia.setOnClickListener(v -> calculate(Operation.DIVIDE));
    }

    private void calculate(Operation operation) {
        String strA = edtA.getText().toString().trim();
        String strB = edtB.getText().toString().trim();

        if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strB)) {
            Toast.makeText(this, R.string.error_empty, Toast.LENGTH_SHORT).show();
            return;
        }

        double a;
        double b;
        try {
            a = Double.parseDouble(strA);
            b = Double.parseDouble(strB);
        } catch (NumberFormatException e) {
            Toast.makeText(this, R.string.error_invalid_number, Toast.LENGTH_SHORT).show();
            return;
        }

        edtB.setError(null);

        double result;
        switch (operation) {
            case ADD:
                result = a + b;
                break;
            case SUBTRACT:
                result = a - b;
                break;
            case MULTIPLY:
                result = a * b;
                break;
            case DIVIDE:
                if (b == 0) {
                    edtB.setError(getString(R.string.error_divide_by_zero));
                    edtKQ.setText("");
                    return;
                }
                result = a / b;
                break;
            default:
                return;
        }

        edtKQ.setText(resultFormat.format(result + 0.0));
    }
}
