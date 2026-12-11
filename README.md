# Мастерская

Офлайн-каталог вымышленной керамической студии для iOS и Android. В каталоге восемь изделий. Их можно отфильтровать, открыть карточку с описанием и сохранить в избранное. Избранное остаётся на устройстве после закрытия приложения.

| | Каталог | Изделие | Избранное |
|---|---|---|---|
| iOS | <img src="screenshots/ios-catalog.jpg" width="220" alt="Каталог на iOS"> | <img src="screenshots/ios-detail.jpg" width="220" alt="Карточка изделия на iOS"> | <img src="screenshots/ios-saved.jpg" width="220" alt="Избранное на iOS"> |
| Android | <img src="screenshots/android-catalog.jpg" width="220" alt="Каталог на Android"> | <img src="screenshots/android-detail.jpg" width="220" alt="Карточка изделия на Android"> | <img src="screenshots/android-saved.jpg" width="220" alt="Избранное на Android"> |

## Сборка

**iOS** — Xcode 26 или новее, iOS 26 или новее, XcodeGen.

```sh
cd ios
xcodegen generate
open Masterskaya.xcodeproj
```

Выберите симулятор iPhone и запустите схему Masterskaya.

**Android** — JDK 17, Android SDK 35 и Build Tools 35.0.1. Минимальная версия Android — 8.0 (API 26).

```sh
cd android
./gradlew :app:assembleDebug
```

APK появится в `android/app/build/outputs/apk/debug/app-debug.apk`. Чтобы запустить приложение в эмуляторе, можно открыть папку `android` в Android Studio и выбрать модуль `app`.

## Исходники

- `ios/` — SwiftUI и UserDefaults.
- `android/` — Kotlin, Jetpack Compose, Material 3 и SharedPreferences.
- `shared/` — общий каталог JSON и фотографии изделий. Данные и фотографии входят в обе сборки.

Код опубликован под [лицензией MIT](LICENSE). Предметные фотографии сгенерированы для демопроекта с помощью ImageGen. Изделия и цены вымышлены. [Происхождение изображений](docs/imagery.md)
