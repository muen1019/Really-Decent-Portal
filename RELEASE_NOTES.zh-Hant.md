# Really Decent Portal 發行說明

[English](RELEASE_NOTES.md)

## 0.1.11

- 新增 Samsung DeX 與相容 Android 裝置的原生系統快捷鍵攔截。在遠端桌面取得焦點時，可將支援的 Alt+Tab、Windows 鍵等快捷鍵轉送至 Windows，無須開啟無障礙服務。
- Android 16 QPR2（API 36.1）以上使用官方鍵盤攔截 API，較舊的相容 Samsung 裝置使用 DeX API。遠端桌面失焦或斷線時會解除攔截。
- 設定新增「原生系統快捷鍵攔截（DeX / Android）」，預設啟用。實際支援的快捷鍵取決於裝置與韌體。
- 使用相同正式簽章的舊版可直接升級，保留已儲存的連線及設定。

[下載 0.1.11](https://github.com/muen1019/Really-Decent-Portal/releases/tag/v0.1.11)

## 0.1.10

- 在螢幕觸控板上慢滑時，游標移動更精準。快速滑動後抬手，游標會沿原方向繼續移動一小段並逐漸停下。再次觸碰螢幕即可立即停止。
- 放大遠端桌面，或螢幕鍵盤遮住部分桌面時，螢幕觸控板的游標靠近可見區域邊緣，畫面會隨之移動。
- App 啟動圖示和 README 圖示的圖案四周都留出更多空間。

[下載 0.1.10](https://github.com/muen1019/Really-Decent-Portal/releases/tag/v0.1.10)

## 0.1.9

更新 Android 啟動圖示，採用深青底、疊在桌機螢幕前方的淺青色平板，以及金色遠端連線雙箭頭。圖案與專案 README 一致。

## 0.1.8

### 螢幕觸控板

- 在螢幕觸控板模式下，單指輕觸兩下，第二下按住並移動即可用左鍵拖曳。第二下的落點容許些微偏移。快速點兩下並抬手仍可雙擊。
- 雙指輕點，或單指靜止長按後抬手，可送出右鍵。雙指輕觸兩下，第二下按住並移動即可用右鍵拖曳。
- 雙指平移可水平或垂直捲動遠端內容。雙指捏合或張開會調整 Android 畫面上整個遠端桌面的顯示大小。

開啟「輕觸兩下拖曳」時，單次輕點可能會等到 Android 的雙擊判定時間結束才送出。關閉設定可在抬手時立即送出點擊。

### 下載

簽署版 `Really-Decent-Portal-0.1.8-arm64-v8a.apk` 適用於 Android 10（API 29）以上的 ARM64 裝置。請用 `SHA256SUMS.txt` 或 `RELEASE_ARTIFACTS.json` 核對 APK 及同版的 `Really-Decent-Portal-0.1.8-source.zip`。配對的來源 ZIP 內含建置說明與授權告知。GitHub 自動產生的 **Source code** 下載取自 `v0.1.8` 標籤。

[0.1.8 發行頁](https://github.com/muen1019/Really-Decent-Portal/releases/tag/v0.1.8)
