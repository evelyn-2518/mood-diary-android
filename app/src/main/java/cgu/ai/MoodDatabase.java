package cgu.ai;
import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {MoodEntry.class}, version = 1)
public abstract class MoodDatabase extends RoomDatabase {
    public abstract MoodDao moodDao();
}
