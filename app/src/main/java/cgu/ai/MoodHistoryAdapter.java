package cgu.ai;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MoodHistoryAdapter extends RecyclerView.Adapter<MoodHistoryAdapter.ViewHolder> {

    private List<MoodEntry> moodList;

    public MoodHistoryAdapter(List<MoodEntry> moodList) {
        this.moodList = moodList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView dateTextView, diaryTextView;
        ImageView moodImageView;

        public ViewHolder(View view) {
            super(view);
            dateTextView = view.findViewById(R.id.itemDateText);
            diaryTextView = view.findViewById(R.id.itemDiaryText);
            moodImageView = view.findViewById(R.id.itemMoodImage);
        }
    }

    @Override
    public MoodHistoryAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_mood_history, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        MoodEntry entry = moodList.get(position);
        holder.dateTextView.setText(entry.getDate());
        holder.diaryTextView.setText(entry.getContent());


        int moodResId = MoodUtils.getImageResId(entry.getMood()); // 自定工具轉換心情
        holder.moodImageView.setImageResource(moodResId);
    }

    @Override
    public int getItemCount() {
        return moodList.size();
    }
}

