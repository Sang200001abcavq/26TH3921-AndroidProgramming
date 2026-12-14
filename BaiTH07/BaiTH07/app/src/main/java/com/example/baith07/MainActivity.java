package com.example.baith07;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ArrayList<String> dsTenTinhThanhGoc;
    private ArrayList<String> dsTenTinhThanhVN;
    private ArrayAdapter<String> adapterTinhThanh;

    private TextView tvHeader;
    private TextView tvEmpty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            Insets ime = insets.getInsets(WindowInsetsCompat.Type.ime());
            v.setPadding(
                    systemBars.left,
                    systemBars.top,
                    systemBars.right,
                    Math.max(systemBars.bottom, ime.bottom)
            );
            return insets;
        });

        tvHeader = findViewById(R.id.tvHeader);
        tvEmpty = findViewById(R.id.tvEmpty);
        ListView lvTinhThanh = findViewById(R.id.lvTinhThanh);
        SearchView searchTinhThanh = findViewById(R.id.searchTinhThanh);

        // B1. Chuẩn bị dữ liệu 34 tỉnh, thành phố hiện tại của Việt Nam
        dsTenTinhThanhGoc = TinhThanhHelper.getDanhSachTinhThanh();
        dsTenTinhThanhVN = new ArrayList<>(dsTenTinhThanhGoc);

        // B2. Tạo adapter và gắn vào ListView
        adapterTinhThanh = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                dsTenTinhThanhVN
        );
        lvTinhThanh.setAdapter(adapterTinhThanh);
        updateHeaderAndEmptyState("");

        // B3. Xử lý sự kiện chọn một tỉnh/thành trên ListView
        lvTinhThanh.setOnItemClickListener((parent, view, position, id) -> {
            String tenTinhThanh = dsTenTinhThanhVN.get(position);
            Toast.makeText(
                    MainActivity.this,
                    getString(R.string.selected_province_message, tenTinhThanh),
                    Toast.LENGTH_SHORT
            ).show();
        });

        // B4. Xử lý tìm kiếm theo thời gian thực
        searchTinhThanh.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                filterList(query);
                searchTinhThanh.clearFocus();
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterList(newText);
                return true;
            }
        });
    }

    private void filterList(String query) {
        List<String> filtered = TinhThanhHelper.filterTinhThanh(dsTenTinhThanhGoc, query);
        dsTenTinhThanhVN.clear();
        dsTenTinhThanhVN.addAll(filtered);
        adapterTinhThanh.notifyDataSetChanged();
        updateHeaderAndEmptyState(query);
    }

    private void updateHeaderAndEmptyState(String query) {
        boolean isSearching = query != null && !query.trim().isEmpty();
        if (isSearching) {
            tvHeader.setText(getString(
                    R.string.header_filtered_provinces,
                    dsTenTinhThanhVN.size(),
                    dsTenTinhThanhGoc.size()
            ));
        } else {
            tvHeader.setText(getString(R.string.header_all_provinces, dsTenTinhThanhGoc.size()));
        }
        tvEmpty.setVisibility(dsTenTinhThanhVN.isEmpty() ? View.VISIBLE : View.GONE);
    }
}
