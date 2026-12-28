# 心情日記 Mood Diary（Android）

大二下「行動應用程式」期末專題，用 Java 開發的 Android 心情日記。

## 功能

- 月曆選日期，用圖示記錄當天心情（快樂、難過、生氣、愛心、想睡）
- 輸入日記文字並即時預覽，可用調色盤自訂文字顏色
- 心情圖示直接顯示在月曆上，點選日期可查看內容
- 以列表瀏覽心情紀錄

## 使用技術

| 用途 | 套件 |
|---|---|
| 月曆 | `material-calendarview`（自訂 `DayViewDecorator`） |
| 調色盤 | `AmbilWarna` |
| 列表 | `RecyclerView` |
| 資料庫 | `Room`（`MoodEntry`、`MoodDao`、`MoodDatabase`） |

## 程式結構

```
app/src/main/
├── java/cgu/ai/
│   ├── MainActivity.java        月曆、編輯對話框、月曆圖示
│   ├── HistoryActivity.java     歷史紀錄頁
│   ├── Mood*Adapter.java        列表顯示
│   └── MoodEntry / Dao / Database.java   Room 資料層
└── res/layout/                  畫面配置
```

## 目前狀態

這裡保存的是課堂繳交的原始碼，**不是可以直接編譯的完整專案**：

- 缺少 Gradle 設定、`AndroidManifest.xml`、心情圖示（`drawable`）和 `item_mood.xml`
- 主畫面的紀錄目前存在記憶體，尚未寫入 Room，關閉 App 後不會保留
