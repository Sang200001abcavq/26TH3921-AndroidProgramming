package till.edu.baith08;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;

public class LandScapeAdapter extends RecyclerView.Adapter<LandScapeAdapter.ItemViewHolder> {
    private final Context context;
    private ArrayList<LandScape> lstData;

    public LandScapeAdapter(Context context, ArrayList<LandScape> lstData) {
        this.context = context;
        this.lstData = lstData;
    }

    public void filterList(ArrayList<LandScape> filteredList) {
        this.lstData = filteredList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(context);
        View vItem = layoutInflater.inflate(R.layout.item_landscape, parent, false);
        return new ItemViewHolder(vItem);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
        // Animation xuất hiện mượt mà cho item
        holder.itemView.startAnimation(AnimationUtils.loadAnimation(context, R.anim.item_animation_fall_down));

        LandScape landScape = lstData.get(position);

        holder.tvLandScapeName.setText(landScape.getLandScapeCaption());
        holder.tvLocation.setText("📍 " + landScape.getLocation());
        holder.tvCaption.setText(landScape.getDescription());
        holder.tvCategory.setText(landScape.getCategory());
        holder.tvRating.setText("⭐ " + landScape.getRating());

        // Ánh xạ id drawable dự phòng
        String pkgName = context.getPackageName();
        int resId = context.getResources().getIdentifier(landScape.getLandScapeFileName(), "drawable", pkgName);
        final int imageId = (resId != 0) ? resId : R.drawable.ic_launcher_background;

        // Tải hình ảnh thực tế từ URL qua Glide (với fallback drawable)
        if (landScape.getImageUrl() != null && !landScape.getImageUrl().isEmpty()) {
            Glide.with(context)
                    .load(landScape.getImageUrl())
                    .placeholder(imageId)
                    .error(imageId)
                    .centerCrop()
                    .into(holder.imgLandScape);
        } else {
            holder.imgLandScape.setImageResource(imageId);
        }

        // Trạng thái Yêu thích
        if (landScape.isFavorite()) {
            holder.btnFavorite.setImageResource(android.R.drawable.btn_star_big_on);
        } else {
            holder.btnFavorite.setImageResource(android.R.drawable.btn_star_big_off);
        }

        // Sự kiện Click nút Yêu Thích
        holder.btnFavorite.setOnClickListener(v -> {
            boolean currentFav = landScape.isFavorite();
            landScape.setFavorite(!currentFav);
            notifyItemChanged(position);

            String status = landScape.isFavorite() ? "Đã thêm vào yêu thích! ❤️" : "Đã bỏ yêu thích!";
            Toast.makeText(context, landScape.getLandScapeCaption() + ": " + status, Toast.LENGTH_SHORT).show();
        });

        // Sự kiện Click xem chi tiết (BottomSheet Dialog)
        holder.itemView.setOnClickListener(v -> showDetailBottomSheet(landScape, imageId));
    }

    private void showDetailBottomSheet(LandScape item, int imageId) {
        BottomSheetDialog dialog = new BottomSheetDialog(context);
        View dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_landscape_detail, null);

        ImageView img = dialogView.findViewById(R.id.dialogImageView);
        TextView tvTitle = dialogView.findViewById(R.id.dialogTitle);
        TextView tvLocation = dialogView.findViewById(R.id.dialogLocation);
        TextView tvCategory = dialogView.findViewById(R.id.dialogCategory);
        TextView tvRating = dialogView.findViewById(R.id.dialogRating);
        TextView tvDescription = dialogView.findViewById(R.id.dialogDescription);
        MaterialButton btnClose = dialogView.findViewById(R.id.buttonCloseDialog);

        if (item.getImageUrl() != null && !item.getImageUrl().isEmpty()) {
            Glide.with(context)
                    .load(item.getImageUrl())
                    .placeholder(imageId)
                    .error(imageId)
                    .centerCrop()
                    .into(img);
        } else {
            img.setImageResource(imageId);
        }

        tvTitle.setText(item.getLandScapeCaption());
        tvLocation.setText("📍 " + item.getLocation());
        tvCategory.setText(item.getCategory());
        tvRating.setText("⭐ " + item.getRating());
        tvDescription.setText(item.getDescription());

        btnClose.setOnClickListener(v -> dialog.dismiss());

        dialog.setContentView(dialogView);
        dialog.show();
    }

    @Override
    public int getItemCount() {
        return lstData.size();
    }

    public static class ItemViewHolder extends RecyclerView.ViewHolder {
        ImageView imgLandScape;
        TextView tvLandScapeName;
        TextView tvLocation;
        TextView tvCaption;
        TextView tvCategory;
        TextView tvRating;
        ImageButton btnFavorite;

        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);
            imgLandScape = itemView.findViewById(R.id.imageViewLandScape);
            tvLandScapeName = itemView.findViewById(R.id.textViewLandScapeName);
            tvLocation = itemView.findViewById(R.id.textViewLocation);
            tvCaption = itemView.findViewById(R.id.textViewCaption);
            tvCategory = itemView.findViewById(R.id.textViewCategory);
            tvRating = itemView.findViewById(R.id.textViewRating);
            btnFavorite = itemView.findViewById(R.id.buttonFavorite);
        }
    }
}
