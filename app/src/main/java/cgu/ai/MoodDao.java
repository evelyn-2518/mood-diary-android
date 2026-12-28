package cgu.ai;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Delete;
import androidx.room.Update;

import java.util.List;

@Dao
public interface MoodDao {

    // 取得所有心情紀錄（你如果有用到這個也可以保留）
    @Query("SELECT * FROM mood_table")
    List<MoodEntry> getAll();

    // 根據日期取得單筆紀錄
    @Query("SELECT * FROM mood_table WHERE date = :date LIMIT 1")
    MoodEntry getMoodByDate(String date);
    @Delete
    void deleteMood(MoodEntry moodEntry);
    @Insert
    void insert(MoodEntry entry);
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertMood(MoodEntry moodEntry);
    @Update
    void update(MoodEntry entry);

    @Delete
    void delete(MoodEntry entry);
}
