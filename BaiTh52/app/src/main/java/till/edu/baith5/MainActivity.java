package till.edu.baith5;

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
import androidx.core.view.WindowInsetsControllerCompat;

public class MainActivity extends AppCompatActivity {

    private EditText edtSoThuNhat;
    private EditText edtSoThuHai;
    private EditText edtKetQua;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        WindowInsetsControllerCompat insetsController =
                WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        insetsController.setAppearanceLightStatusBars(false);

        View appBar = findViewById(R.id.appBar);
        View contentScroll = findViewById(R.id.contentScroll);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            appBar.setPadding(systemBars.left, systemBars.top, systemBars.right, 0);
            contentScroll.setPadding(systemBars.left, 0, systemBars.right, systemBars.bottom);
            return insets;
        });

        timDieuKhien();

        Button btnCong = findViewById(R.id.btnCong);
        Button btnTru = findViewById(R.id.btnTru);
        Button btnNhan = findViewById(R.id.btnNhan);
        Button btnChia = findViewById(R.id.btnChia);

        // C2: Inline anonymous listener
        btnCong.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double[] operands = readOperands();
                if (operands == null) {
                    return;
                }
                double ketQua = operands[0] + operands[1];
                edtKetQua.setText(String.valueOf(ketQua));
            }
        });

        btnTru.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double[] operands = readOperands();
                if (operands == null) {
                    return;
                }
                double ketQua = operands[0] - operands[1];
                edtKetQua.setText(String.valueOf(ketQua));
            }
        });

        btnNhan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double[] operands = readOperands();
                if (operands == null) {
                    return;
                }
                double ketQua = operands[0] * operands[1];
                edtKetQua.setText(String.valueOf(ketQua));
            }
        });

        btnChia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double[] operands = readOperands();
                if (operands == null) {
                    return;
                }
                if (operands[1] == 0.0) {
                    edtKetQua.setText("");
                    Toast.makeText(MainActivity.this, R.string.err_divide_by_zero, Toast.LENGTH_SHORT).show();
                    return;
                }
                double ketQua = operands[0] / operands[1];
                edtKetQua.setText(String.valueOf(ketQua));
            }
        });
    }

    private void timDieuKhien() {
        edtSoThuNhat = findViewById(R.id.edtSoThuNhat);
        edtSoThuHai = findViewById(R.id.edtSoThuHai);
        edtKetQua = findViewById(R.id.edtKetQua);
    }

    private double[] readOperands() {
        String strSo1 = edtSoThuNhat.getText().toString().trim();
        String strSo2 = edtSoThuHai.getText().toString().trim();

        if (TextUtils.isEmpty(strSo1) || TextUtils.isEmpty(strSo2)) {
            Toast.makeText(this, R.string.err_empty_input, Toast.LENGTH_SHORT).show();
            return null;
        }

        try {
            double so1 = Double.parseDouble(strSo1);
            double so2 = Double.parseDouble(strSo2);
            return new double[]{so1, so2};
        } catch (NumberFormatException e) {
            Toast.makeText(this, R.string.err_invalid_number, Toast.LENGTH_SHORT).show();
            return null;
        }
    }
}