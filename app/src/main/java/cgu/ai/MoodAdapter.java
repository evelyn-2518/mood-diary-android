package cgu.ai;

import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MoodAdapter extends RecyclerView.Adapter<MoodAdapter.MoodViewHolder> {


    private List<MoodEntry> moodList;
    public MoodAdapter(List<MoodEntry> moodList) {
        this.moodList = moodList;
    }



    @NonNull
    @Override
    public MoodViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_mood, parent, false); // 修改為正確的項目 layout
        return new MoodViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MoodViewHolder holder, int position) {
        MoodEntry entry = moodList.get(position);
        holder.dateTextView.setText(entry.getDate());
        holder.moodTextView.setText(entry.getMood());
        holder.moodImageView.setImageResource(entry.getImageResId());
        MoodEntry mood = moodList.get(position);
        holder.dateTextView.setText(mood.getDate()); // ✅ 使用 getDate()
// 顯示日期
        GradientDrawable bg = (GradientDrawable) holder.colorCircle.getBackground();
        bg.setColor(entry.getColor());
        // 點擊後顯示 Dialog 補充資訊
        holder.itemView.setOnClickListener(v -> {
            View dialogView = LayoutInflater.from(v.getContext()).inflate(R.layout.dialog_mood_detail, null);
            TextView dialogDate = dialogView.findViewById(R.id.dialogDate);
            EditText dialogMoodEdit = dialogView.findViewById(R.id.dialogMoodEditText);

            dialogDate.setText(entry.getDate());
            dialogMoodEdit.setText(entry.getMood()); // 原始心情填入

            new androidx.appcompat.app.AlertDialog.Builder(v.getContext())
                    .setTitle("編輯心情日記")
                    .setView(dialogView)
                    .setPositiveButton("儲存", (dialog, which) -> {
                        // 更新 MoodEntry 內容
                        String updatedMood = dialogMoodEdit.getText().toString();
                        entry.setMood(updatedMood);         // 更新模型
                        notifyItemChanged(position);        // 更新畫面

                        // TODO: 如果有用 Room，這裡也要更新資料庫，例如：
                        // moodDao.update(entry);

                    })
                    .setNegativeButton("取消", null)
                    .show();
        });

    }


    @Override
    public int getItemCount() {
        return moodList.size();
    }
    public void updateData(List<MoodEntry> newList) {
        moodList.clear();
        moodList.addAll(newList);
        notifyDataSetChanged();  // 🔁 更新 RecyclerView
    }

    static class MoodViewHolder extends RecyclerView.ViewHolder {
        TextView dateTextView;
        TextView moodTextView;
        View colorCircle;
        ImageView moodImageView;

        public MoodViewHolder(@NonNull View itemView) {
            super(itemView);
            dateTextView = itemView.findViewById(R.id.dateTextView);
            moodTextView = itemView.findViewById(R.id.moodTextView);
            moodImageView = itemView.findViewById(R.id.moodImageView);
            colorCircle = itemView.findViewById(R.id.colorCircle);
        }
    }
}
