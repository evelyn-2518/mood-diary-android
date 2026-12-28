package cgu.ai;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "mood_table")
public class MoodEntry {

    @PrimaryKey(autoGenerate = true)
    private int id;

    @NonNull
    private String date;

    private String mood;

    private int imageResId;

    private int color;

    private String content;  // 新增內容欄位

    public MoodEntry() {}

    public MoodEntry(@NonNull String date, String mood, int imageResId, int color, String content) {
        this.date = date;
        this.mood = mood;
        this.imageResId = imageResId;
        this.color = color;
        this.content = content;
    }

    // getter 和 setter
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    @NonNull
    public String getDate() {
        return date;
    }
    public void setDate(@NonNull String date) {
        this.date = date;
    }

    public String getMood() {
        return mood;
    }
    public void setMood(String mood) {
        this.mood = mood;
    }

    public int getImageResId() {
        return imageResId;
    }
    public void setImageResId(int imageResId) {
        this.imageResId = imageResId;
    }

    public int getColor() {
        return color;
    }
    public void setColor(int color) {
        this.color = color;
    }
    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

}
