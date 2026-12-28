package cgu.ai;

import java.util.HashMap;
import java.util.Map;

public class MoodUtils {

    private static final Map<String, Integer> moodImageMap = new HashMap<>();

    static {
        moodImageMap.put("開心", R.drawable.happy);      // 你要自己替換正確資源
        moodImageMap.put("難過", R.drawable.sad);
        moodImageMap.put("生氣", R.drawable.angry);
        // 加更多心情與對應圖片
    }

    public static int getImageResId(String mood) {
        Integer resId = moodImageMap.get(mood);
        return resId != null ? resId : R.drawable.default_mood; // fallback 圖片
    }
}
