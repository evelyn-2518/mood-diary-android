package cgu.ai;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;

import java.util.List;

public class HistoryActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private MoodAdapter adapter;
    private Button backToMainButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        recyclerView = findViewById(R.id.recyclerViewHistory);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // 初始化 Room 資料庫並取得資料
        MoodDatabase db = Room.databaseBuilder(getApplicationContext(),
                MoodDatabase.class, "mood_db").allowMainThreadQueries().build();
        List<MoodEntry> moodList = db.moodDao().getAll();


        // 設定 RecyclerView adapter
        adapter = new MoodAdapter(moodList);
        recyclerView.setAdapter(adapter);

        // 初始化並設置返回主頁面按鈕
        backToMainButton = findViewById(R.id.buttonBackToMain);
        backToMainButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // 關閉此頁面，返回主頁
            }
        });
    }
}
