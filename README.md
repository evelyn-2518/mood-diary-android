# 心情日記（Android App）

大二下「行動應用程式」期末專題。用 Java 開發的 Android 日記 App，可以在月曆上用圖示記錄每天的心情，並寫下日記文字。

> **注意**：這裡保存的是課堂繳交的原始碼，缺少部分專案檔案，**無法直接編譯**。需要補的內容見[重建專案](#重建專案)。

## 目錄

- [設計動機](#設計動機)
- [畫面截圖](#畫面截圖)
- [功能](#功能)
- [操作流程](#操作流程)
- [使用技術](#使用技術)
- [程式結構](#程式結構)
- [實作重點](#實作重點)
- [重建專案](#重建專案)
- [已知限制](#已知限制)
- [未來改進](#未來改進)

## 設計動機

平常有寫日記的習慣，但想知道某天的心情時，得重讀長篇內容才找得到。看過類似的 App 只有 iOS 版本，於是決定自己做一個 Android 版：用月曆上的圖示一眼看出心情，也能自訂文字顏色。

一次補寫好幾天的日記時容易搞混，所以在主畫面下方加入紀錄列表，方便對照。

## 畫面截圖

| 月曆 | 編輯心情 | 查看日記 | 紀錄列表 |
|:---:|:---:|:---:|:---:|
| <img src="docs/images/calendar.png" width="200" alt="月曆"> | <img src="docs/images/edit.png" width="200" alt="編輯心情"> | <img src="docs/images/detail.png" width="200" alt="查看日記"> | <img src="docs/images/history.png" width="200" alt="紀錄列表"> |

## 功能

- **月曆檢視**：在月曆上選擇日期，已記錄的日期會顯示心情圖示
- **五種心情**：快樂、難過、生氣、愛心、想睡
- **日記文字**：輸入時即時預覽
- **自訂文字顏色**：用調色盤挑選，月曆上的日期文字也會套用
- **查看紀錄**：點選有紀錄的日期，會跳出當天的內容
- **紀錄列表**：在主畫面下方列出已儲存的心情

## 操作流程

```
選擇日期 ──> 按「編輯心情」──> 選圖示、輸入文字、選顏色 ──> 儲存
   │                                                        │
   └── 該日已有紀錄時，顯示日記內容                         └── 更新月曆圖示與列表
```

沒有先選日期就按「編輯心情」時，會提示先選擇日期。

## 使用技術

| 用途 | 技術 |
|---|---|
| 程式語言 | Java |
| 月曆元件 | `material-calendarview` |
| 調色盤 | `AmbilWarna` |
| 列表 | `RecyclerView` |
| 本機資料庫 | `Room`（已定義資料層，主畫面尚未串接） |
| 介面 | XML Layout、`AlertDialog` |

## 程式結構

```
app/src/main/
├── java/cgu/ai/
│   ├── MainActivity.java         主畫面：月曆、編輯對話框、紀錄列表
│   ├── HistoryActivity.java      歷史紀錄頁，從 Room 讀取資料
│   ├── MoodAdapter.java          心情列表，點擊可編輯文字
│   ├── MoodHistoryAdapter.java   歷史紀錄列表
│   ├── EmojiDecorator.java       在月曆日期上顯示圖示
│   ├── MoodUtils.java            心情文字與圖示的對應
│   ├── MoodEntry.java            Room 資料表
│   ├── MoodDao.java              資料庫操作
│   └── MoodDatabase.java         Room 資料庫
└── res/layout/
    ├── activity_main.xml         主畫面
    ├── activity_history.xml      歷史紀錄頁
    ├── dialog_edit_mood.xml      編輯心情對話框
    ├── dialog_mood_detail.xml    補充內容對話框
    └── item_mood_history.xml     列表項目
```

### 資料表 `mood_table`

| 欄位 | 型別 | 說明 |
|---|---|---|
| `id` | int | 主鍵，自動遞增 |
| `date` | String | 日期 |
| `mood` | String | 心情 |
| `imageResId` | int | 圖示資源編號 |
| `color` | int | 文字顏色 |
| `content` | String | 日記內容 |

## 實作重點

**在月曆上顯示心情**
自訂 `MoodDecorator`（實作 `DayViewDecorator`），把心情圖示設為日期背景，並用 `ForegroundColorSpan` 套用文字顏色。每次儲存後會清除舊的裝飾器，再依紀錄重新加入。

**即時預覽**
編輯對話框以 `TextWatcher` 監聽輸入，同步更新預覽文字；調色盤選好顏色後也會立即反映。

**一天一筆紀錄**
主畫面用 `Map<CalendarDay, MoodRecord>` 保存資料，以日期為鍵，重新編輯會覆蓋當天內容。

## 重建專案

1. 在 Android Studio 建立 Java 專案，套件名稱設為 `cgu.ai`
2. 把本專案的 `app/src/main` 內容複製進去
3. 在 Gradle 加入 RecyclerView、Room（含 annotation processor）、material-calendarview 與 AmbilWarna。程式把月份當成從 0 開始計算（`getMonth() + 1`），請選用符合這個行為的 1.x 版 material-calendarview
4. 在 `AndroidManifest.xml` 註冊 `MainActivity` 與 `HistoryActivity`
5. 補上缺少的資源：

| 缺少的檔案 | 說明 |
|---|---|
| `res/drawable/` | `happy`、`sad`、`angry`、`love`、`sleepy`、`default_mood` |
| `res/layout/item_mood.xml` | 需包含 `dateTextView`、`moodTextView`、`moodImageView`、`colorCircle` |
| `res/values/colors.xml` | 需包含 `purple_200` |

以上步驟是依程式碼整理的，尚未實際重建測試。

## 已知限制

- 主畫面的紀錄只存在記憶體，**關閉 App 後不會保留**
- `HistoryActivity` 已完成，但主畫面還沒有進入的按鈕
- 編輯時內容會立即寫入暫存資料，按「取消」不會還原
- `MoodUtils` 只對應開心、難過、生氣三種心情

## 未來改進

- 主畫面改用 Room 存取，並在背景執行緒操作資料庫
- 加入歷史紀錄頁入口、搜尋與刪除功能
- 統計每月心情分布
