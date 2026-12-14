package till.edu.baith08;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.Chip;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<LandScape> recyclerViewData;
    private LandScapeAdapter landScapeAdapter;
    private RecyclerView recyclerViewLandScape;
    private EditText editTextSearch;
    private Chip chipVertical, chipGrid, chipHorizontal;
    private FloatingActionButton fabSwitchLayout;

    private int currentLayoutMode = 0; // 0: Vertical, 1: Grid, 2: Horizontal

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

        // 1. Ánh xạ các điều khiển
        recyclerViewLandScape = findViewById(R.id.recyclerViewLandScape);
        editTextSearch = findViewById(R.id.editTextSearch);
        chipVertical = findViewById(R.id.chipVertical);
        chipGrid = findViewById(R.id.chipGrid);
        chipHorizontal = findViewById(R.id.chipHorizontal);
        fabSwitchLayout = findViewById(R.id.fabSwitchLayout);

        // 2. Chuẩn bị dữ liệu mẫu danh thắng Việt Nam với URL hình ảnh thực tế
        recyclerViewData = getVietNamLandscapes();

        // 3. Khởi tạo Adapter
        landScapeAdapter = new LandScapeAdapter(this, recyclerViewData);

        // 4. Mặc định LayoutManager: Cuộn Dọc (LinearLayoutManager)
        setLayoutMode(0);

        // 5. Tìm kiếm thời gian thực (Live Search)
        editTextSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterSearch(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // 6. Chuyển đổi Layout qua các Chip
        chipVertical.setOnClickListener(v -> setLayoutMode(0));
        chipGrid.setOnClickListener(v -> setLayoutMode(1));
        chipHorizontal.setOnClickListener(v -> setLayoutMode(2));

        // 7. FAB Chuyển đổi xoay vòng Layout
        fabSwitchLayout.setOnClickListener(v -> {
            currentLayoutMode = (currentLayoutMode + 1) % 3;
            setLayoutMode(currentLayoutMode);
        });
    }

    private void setLayoutMode(int mode) {
        currentLayoutMode = mode;
        RecyclerView.LayoutManager layoutManager;
        String modeName;

        switch (mode) {
            case 1:
                layoutManager = new GridLayoutManager(this, 2);
                modeName = "Lưới 2 cột (Grid)";
                chipGrid.setChecked(true);
                break;
            case 2:
                layoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
                modeName = "Cuộn ngang (Horizontal)";
                chipHorizontal.setChecked(true);
                break;
            case 0:
            default:
                layoutManager = new LinearLayoutManager(this);
                modeName = "Danh sách dọc (Vertical)";
                chipVertical.setChecked(true);
                break;
        }

        recyclerViewLandScape.setLayoutManager(layoutManager);
        recyclerViewLandScape.setAdapter(landScapeAdapter);
        Toast.makeText(this, "Đã chuyển sang: " + modeName, Toast.LENGTH_SHORT).show();
    }

    private void filterSearch(String text) {
        ArrayList<LandScape> filteredList = new ArrayList<>();
        for (LandScape item : recyclerViewData) {
            if (item.getLandScapeCaption().toLowerCase().contains(text.toLowerCase()) ||
                item.getLocation().toLowerCase().contains(text.toLowerCase()) ||
                item.getCategory().toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(item);
            }
        }
        landScapeAdapter.filterList(filteredList);
    }

    private ArrayList<LandScape> getVietNamLandscapes() {
        ArrayList<LandScape> list = new ArrayList<>();

        list.add(new LandScape(
                "https://images.unsplash.com/photo-1599707367072-cd6ada2bc375?auto=format&fit=crop&w=800&q=80",
                "cot_co_ha_noi",
                "Cột Cờ Hà Nội",
                "Hà Nội, Việt Nam",
                4.9,
                "Di tích lịch sử",
                "Biểu tượng lịch sử kiêu hãnh của thủ đô Hà Nội ngàn năm văn hiến, được xây dựng từ đầu thế kỷ 19 dưới thời nhà Nguyễn."
        ));

        list.add(new LandScape(
                "https://images.unsplash.com/photo-1555939594-58d7cb561ad1?auto=format&fit=crop&w=800&q=80",
                "thap_rua",
                "Tháp Rùa - Hồ Hoàn Kiếm",
                "Hà Nội, Việt Nam",
                4.8,
                "Danh lam thắng cảnh",
                "Ngôi tháp cổ kính nằm giữa lòng Hồ Gươm lung linh, gắn liền với truyền thuyết vua Lê Lợi trả gươm báu cho Rùa Thần."
        ));

        list.add(new LandScape(
                "https://images.unsplash.com/photo-1528127269322-539801943592?auto=format&fit=crop&w=800&q=80",
                "vinh_ha_long",
                "Vịnh Hạ Long",
                "Quảng Ninh, Việt Nam",
                5.0,
                "Kỳ quan thiên nhiên",
                "Di sản thiên nhiên thế giới UNESCO với hàng ngàn hòn đảo đá vôi kỳ vĩ nhô lên từ làn nước xanh ngọc bích."
        ));

        list.add(new LandScape(
                "https://images.unsplash.com/photo-1559592413-7cec4d0cae2b?auto=format&fit=crop&w=800&q=80",
                "pho_co_hoi_an",
                "Phố Cổ Hội An",
                "Quảng Nam, Việt Nam",
                4.9,
                "Di sản văn hóa",
                "Thương cảng cổ kính lãng mạn rực rỡ sắc đèn lồng về đêm, lưu giữ kiến trúc truyền thống Đông - Tây độc đáo."
        ));

        list.add(new LandScape(
                "https://images.unsplash.com/photo-1544644181-1484b3fdfc62?auto=format&fit=crop&w=800&q=80",
                "phong_nha_ke_bang",
                "Vườn Quốc Gia Phong Nha - Kẻ Bàng",
                "Quảng Bình, Việt Nam",
                4.9,
                "Thiên nhiên hoang sơ",
                "Vương quốc hang động thế giới với Động Phong Nha tuyệt đẹp và Sơn Đoòng - hang động tự nhiên lớn nhất hành tinh."
        ));

        list.add(new LandScape(
                "https://images.unsplash.com/photo-1583417319070-4a69db38a482?auto=format&fit=crop&w=800&q=80",
                "trang_an",
                "Quần Thể Danh Thắng Tràng An",
                "Ninh Bình, Việt Nam",
                4.8,
                "Di sản hỗn hợp",
                "Hạ Long trên cạn với hệ thống núi đá vôi kỳ vĩ, sông ngòi uốn lượn và các đền chùa cổ kính linh thiêng."
        ));

        list.add(new LandScape(
                "https://images.unsplash.com/photo-1552465011-b4e21bf6e79a?auto=format&fit=crop&w=800&q=80",
                "ba_na_hills",
                "Bà Nà Hills & Cầu Vàng",
                "Đà Nẵng, Việt Nam",
                4.9,
                "Điểm đến hiện đại",
                "Chốn tiên cảnh trên đỉnh Chúa với Cầu Vàng đôi bàn tay khổng lồ nổi tiếng khắp truyền thông quốc tế."
        ));

        return list;
    }
}
