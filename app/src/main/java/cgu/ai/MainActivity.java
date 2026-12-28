package cgu.ai;  // ✅ 這樣才會對應到 cgu.ai.R
import cgu.ai.MoodAdapter;
import yuku.ambilwarna.AmbilWarnaDialog;

import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.style.ForegroundColorSpan;
import android.view.ViewGroup;
import android.view.View;
import android.view.LayoutInflater;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.EditText;
import android.widget.ImageButton;
import com.prolificinteractive.materialcalendarview.CalendarDay;
import com.prolificinteractive.materialcalendarview.MaterialCalendarView;
import com.prolificinteractive.materialcalendarview.DayViewDecorator;
import com.prolificinteractive.materialcalendarview.DayViewFacade;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private MaterialCalendarView calendarView;
    private Map<CalendarDay, MoodRecord> moodMap = new HashMap<>(); // 日期對應的心情紀錄
    private MoodAdapter moodAdapter;
    private CalendarDay selectedDate; // 用來記錄目前選取的日期
    private List<MoodEntry> allMoodEntries = new ArrayList<>();
    private MoodAdapter adapter;
    private RecyclerView recyclerView;

    private List<MoodEntry> filterMoodEntriesByDate(String selectedDate) {
        List<MoodEntry> filteredList = new ArrayList<>();
        for (MoodEntry entry : allMoodEntries) { // allMoodEntries 是你全部的紀錄清單
            if (entry.getDate().equals(selectedDate)) {
                filteredList.add(entry);
            }
        }
        return filteredList;
    }

    private RecyclerView recyclerViewHistory;
    private List<MoodRecord> filterMoodRecordsByDate(String selectedDate) {
        List<MoodRecord> filteredList = new ArrayList<>();
        for (Map.Entry<CalendarDay, MoodRecord> entry : moodMap.entrySet()) {
            CalendarDay day = entry.getKey();
            String dayStr = day.getYear() + "-" +
                    String.format("%02d", day.getMonth()+1) + "-" +
                    String.format("%02d", day.getDay());
            if (dayStr.equals(selectedDate)) {
                filteredList.add(entry.getValue());
            }
        }
        return filteredList;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        calendarView = findViewById(R.id.calendarView);
        recyclerViewHistory = findViewById(R.id.recyclerViewHistory);
        RecyclerView recyclerView = findViewById(R.id.moodRecyclerView); // 確保你的 layout 有 recyclerView
        adapter = new MoodAdapter(new ArrayList<>()); // 初始化一個空的資料集
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // 設定 RecyclerView
        moodAdapter = new MoodAdapter(new ArrayList<>());
        recyclerViewHistory.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewHistory.setAdapter(moodAdapter);

        calendarView.setOnDateChangedListener((widget, date, selected) -> {
            this.selectedDate = date;
            MoodRecord record = moodMap.get(date);
            if (record != null) {
                // 如果該日期有紀錄，跳出對話框顯示
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle(String.format("日記 %d-%02d-%02d", date.getYear(), date.getMonth()+1, date.getDay()))
                        .setMessage(record.moodText)  // 顯示心情文字
                        .setIcon(record.moodResId)    // 顯示心情圖示
                        .setPositiveButton("關閉", null)
                        .show();
            }
            // 這裡直接用已存在的 moodAdapter，不要重新 new
            List<MoodEntry> testList = new ArrayList<>();
            // 範例：把 List<MoodEntry> 轉成 List<MoodRecord>，簡單範例，請根據實際需求轉換欄位
            List<MoodRecord> moodRecordList = new ArrayList<>();
            for (MoodEntry entry : testList) {
                MoodRecord moodRecord = new MoodRecord();  // 改成 moodRecord 避免重複
                record.moodText = entry.getMood(); // 假設有這些方法
                record.moodResId = entry.getImageResId();
                record.textColor = entry.getColor();
                moodRecordList.add(record);
            }

            moodAdapter.setData(moodRecordList);



            this.selectedDate = date;


        });
        Button btnEditMood = findViewById(R.id.btnEditMood);
        btnEditMood.setOnClickListener(v -> {
            if (selectedDate != null) {
                showMoodEditDialog(selectedDate);
            } else {
                // 可選：提示尚未選日期
                new AlertDialog.Builder(this)
                        .setTitle("請先選擇日期")
                        .setMessage("請在日曆中點選想編輯的日期。")
                        .setPositiveButton("確定", null)
                        .show();
            }
        });

        refreshCalendarDecorators();
    }

    // 顯示編輯心情的 Dialog
    private void showMoodEditDialog(CalendarDay date) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(String.format("編輯 %d-%02d-%02d 心情", date.getYear(), date.getMonth()+1, date.getDay()));

        // 使用自訂 layout
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_edit_mood, null);
        builder.setView(dialogView);

        EditText editTextMood = dialogView.findViewById(R.id.editTextMood);
        TextView textViewPreview = dialogView.findViewById(R.id.textViewPreview);
        ImageView imageViewMood = dialogView.findViewById(R.id.imageViewMood);
        ImageButton btnHappy = dialogView.findViewById(R.id.btnHappy);
        ImageButton btnSad = dialogView.findViewById(R.id.btnSad);
        ImageButton btnAngry = dialogView.findViewById(R.id.btnAngry);
        ImageButton btnLove = dialogView.findViewById(R.id.btnLove);
        ImageButton btnSleepy = dialogView.findViewById(R.id.btnSleepy);

        // 讀取原本資料
        final MoodRecord[] recordWrapper = new MoodRecord[1];
        recordWrapper[0] =moodMap.get(date);

        if (recordWrapper[0] != null) {
            editTextMood.setText(recordWrapper[0].moodText);
            textViewPreview.setText(recordWrapper[0].moodText);
            textViewPreview.setTextColor(recordWrapper[0].textColor);
            imageViewMood.setImageResource(recordWrapper[0].moodResId);
        } else {
            // 預設值
            editTextMood.setText("");
            textViewPreview.setText("");
            textViewPreview.setTextColor(Color.BLACK);
            imageViewMood.setImageResource(R.drawable.happy);
        }

        // 心情 emoji 按鈕
        View.OnClickListener moodClickListener = v -> {
            int resId = R.drawable.happy;
            if (v == btnHappy) resId = R.drawable.happy;
            else if (v == btnSad) resId = R.drawable.sad;
            else if (v == btnAngry) resId = R.drawable.angry;
            else if (v == btnLove) resId = R.drawable.love;
            else if (v == btnSleepy) resId = R.drawable.sleepy;

            imageViewMood.setImageResource(resId);
            recordWrapper[0] = (recordWrapper[0] == null) ? new MoodRecord() : recordWrapper[0];
            recordWrapper[0].moodResId = resId;
            moodMap.put(date, recordWrapper[0]);
        };

        btnHappy.setOnClickListener(moodClickListener);
        btnSad.setOnClickListener(moodClickListener);
        btnAngry.setOnClickListener(moodClickListener);
        btnLove.setOnClickListener(moodClickListener);
        btnSleepy.setOnClickListener(moodClickListener);

        // 找到新的顏色選擇按鈕
        Button colorPickerButton = dialogView.findViewById(R.id.colorPickerButton);

// 點擊開啟顏色選擇器
        colorPickerButton.setOnClickListener(v -> {
            int initialColor = textViewPreview.getCurrentTextColor();

            AmbilWarnaDialog colorPicker = new AmbilWarnaDialog(this, initialColor, new AmbilWarnaDialog.OnAmbilWarnaListener() {
                @Override
                public void onOk(AmbilWarnaDialog dialog, int color) {
                    textViewPreview.setTextColor(color);
                    recordWrapper[0] = (recordWrapper[0] == null) ? new MoodRecord() : recordWrapper[0];
                    recordWrapper[0].textColor = color;
                    moodMap.put(date, recordWrapper[0]);
                }

                @Override
                public void onCancel(AmbilWarnaDialog dialog) {
                    // 不做事
                }
            });
            colorPicker.show();
        });



        // 文字改變同步更新預覽
        editTextMood.addTextChangedListener(new android.text.TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(android.text.Editable s) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                textViewPreview.setText(s);
                recordWrapper[0] = (recordWrapper[0] == null) ? new MoodRecord() : recordWrapper[0];
                recordWrapper[0].moodText = s.toString();
                moodMap.put(date, recordWrapper[0]);
            }
        });

        builder.setPositiveButton("儲存", (dialog, which) -> {
            // 儲存完刷新日曆跟歷史列表
            refreshCalendarDecorators();
            refreshMoodHistory();
        });

        builder.setNegativeButton("取消", null);

        builder.create().show();
    }

    // 重新刷新日曆的裝飾器
    private void refreshCalendarDecorators() {
        calendarView.removeDecorators();
        for (Map.Entry<CalendarDay, MoodRecord> entry : moodMap.entrySet()) {
            CalendarDay day = entry.getKey();
            MoodRecord record = entry.getValue();
            HashSet<CalendarDay> dates = new HashSet<>();
            dates.add(day);
            calendarView.addDecorator(new MoodDecorator(this, record.moodResId, record.textColor, dates));
        }
    }

    // 刷新歷史紀錄 RecyclerView
    private void refreshMoodHistory() {
        List<MoodRecord> records = new ArrayList<>(moodMap.values());
        moodAdapter.setData(records);
    }

    // DayViewDecorator 實作：設定背景圖示及日期文字顏色
    private static class MoodDecorator implements DayViewDecorator {
        private final Drawable drawable;
        private final int textColor;
        private final HashSet<CalendarDay> dates;

        public MoodDecorator(MainActivity activity, int drawableResId, int textColor, HashSet<CalendarDay> dates) {
            this.drawable = ContextCompat.getDrawable(activity, drawableResId);
            this.textColor = textColor;
            this.dates = dates;
        }

        @Override
        public boolean shouldDecorate(CalendarDay day) {
            return dates.contains(day);
        }

        @Override
        public void decorate(DayViewFacade view) {
            view.setBackgroundDrawable(drawable);
            view.addSpan(new ForegroundColorSpan(textColor));
        }
    }

    // 自訂資料類別，用來保存心情文字、圖片與顏色
    private static class MoodRecord {
        String moodText = "";
        int moodResId = R.drawable.happy;
        int textColor = Color.BLACK;
    }

    // RecyclerView Adapter，簡單顯示歷史紀錄的文字及圖片
    private static class MoodAdapter extends RecyclerView.Adapter<MoodAdapter.ViewHolder> {

        private List<MoodRecord> data;

        public MoodAdapter(List<MoodRecord> data) {
            this.data = data;
        }

        public void setData(List<MoodRecord> newData) {
            this.data = newData;
            notifyDataSetChanged();
        }

        @NonNull
        @Override
        public MoodAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_mood_history, parent, false);
            return new ViewHolder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull MoodAdapter.ViewHolder holder, int position) {
            MoodRecord record = data.get(position);
            holder.textView.setText(record.moodText);
            holder.imageView.setImageResource(record.moodResId);
            holder.textView.setTextColor(record.textColor);
        }

        @Override
        public int getItemCount() {
            return data.size();
        }

        static class ViewHolder extends RecyclerView.ViewHolder {
            TextView textView;
            ImageView imageView;

            ViewHolder(View itemView) {
                super(itemView);
                textView = itemView.findViewById(R.id.textViewHistoryMood);
                imageView = itemView.findViewById(R.id.imageViewHistoryMood);
            }
        }
    }

}

