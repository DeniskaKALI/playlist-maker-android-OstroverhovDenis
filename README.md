# PlaylistMaker

Android-приложение для поиска музыки через iTunes API, сохранения треков в избранное и управления плейлистами.

> 📋 **Примечание**: Проект находится в процессе рефакторинга. Многие компоненты имеют суффикс `App` для согласования имён в рамках учебного задания.

## 🎯 Функциональность

- 🔍 Поиск треков через iTunes API с историей запросов
- ▶️ Воспроизведение 30-секундного превью трека
- ❤️ Добавление и удаление треков из избранного
- 📁 Создание плейлистов с названием, описанием и обложкой
- ➕➖ Добавление и удаление треков из плейлистов
- 🌓 Тёмная и светлая тема с сохранением выбора

## 🛠 Технологический стек

| Компонент | Версия | Назначение |
|-----------|--------|------------|
| **Kotlin** | 2.0.21 | Язык разработки |
| **Jetpack Compose** | BOM 2024.09.00 | Declarative UI |
| **Android SDK** | minSdk 29 · targetSdk 36 · compileSdk 36 | Платформа |
| **Android Gradle Plugin** | 8.13.2 | Сборка проекта |
| **Navigation Compose** | 2.9.6 | Навигация между экранами |
| **Room** | 2.7.2 | Локальное хранение (треки, плейлисты, связи) |
| **DataStore Preferences** | 1.1.7 | История поиска и настройки темы |
| **Retrofit + Gson** | 3.0.0 | HTTP-клиент для iTunes API |
| **Coil** | 2.7.0 | Загрузка и кэширование изображений |
| **Coroutines / Flow** | — | Асинхронность и реактивные потоки данных |

## 📋 Требования

- **Android Studio** Meerkat 2025.1.1 или новее
- **JDK** 11
- Устройство или эмулятор с **Android 10+** (API 29)

## 🚀 Сборка и запуск

1. Клонируйте репозиторий:

```bash
   git clone https://github.com/DeniskaKALI/playlist-maker-android-OstroverhovDenis.git
```

2. Откройте проект в Android Studio:  
   **File → Open** → выберите корневую папку проекта.

3. Дождитесь завершения синхронизации Gradle (индикатор внизу окна).

4. Подключите устройство или запустите эмулятор (API 29+).

5. Запустите приложение:  
   **Run → Run 'app'** или нажмите `Shift + F10`.

## 🗂 Структура проекта

```
playlist-maker-android/
├── app/                                    # Модуль приложения
│   ├── build.gradle.kts
│   ├── proguard-rules.pro
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml
│       │   ├── java/com/practicum/playlistmaker/
│       │   │   ├── creator/
│       │   │   │   └── AppCreator.kt                 # Ручной DI: сборка зависимостей
│       │   │   ├── data/                             # Слой данных
│       │   │   │   ├── db/
│       │   │   │   │   ├── dao/
│       │   │   │   │   │   ├── PlaylistAppDao.kt
│       │   │   │   │   │   ├── PlaylistAppTrackDao.kt
│       │   │   │   │   │   └── TrackAppDao.kt
│       │   │   │   │   ├── entity/
│       │   │   │   │   │   ├── PlaylistAppEntity.kt
│       │   │   │   │   │   ├── PlaylistAppTrackCrossRef.kt
│       │   │   │   │   │   └── TrackAppEntity.kt
│       │   │   │   │   ├── mapper/
│       │   │   │   │   │   └── DbAppMappers.kt
│       │   │   │   │   ├── model/
│       │   │   │   │   │   └── PlaylistWithAppTracks.kt
│       │   │   │   │   └── PlaylistAppDatabase.kt
│       │   │   │   ├── dto/
│       │   │   │   │   ├── BaseAppResponse.kt
│       │   │   │   │   ├── SearchHistoryEntryDto.kt
│       │   │   │   │   ├── TrackAppDto.kt
│       │   │   │   │   ├── TrackDtoAppMapper.kt
│       │   │   │   │   ├── TrackSearchAppRequest.kt
│       │   │   │   │   └── TracksSearchAppResponse.kt
│       │   │   │   ├── network/
│       │   │   │   │   ├── ITunesApiAppFactory.kt
│       │   │   │   │   ├── ITunesApiAppService.kt
│       │   │   │   │   ├── NetworkAppClient.kt
│       │   │   │   │   ├── PlaylistApp.kt
│       │   │   │   │   ├── PlaylistsAppRepositoryImpl.kt
│       │   │   │   │   ├── RetrofitNetworkAppClient.kt
│       │   │   │   │   ├── SearchHistoryAppRepositoryImpl.kt
│       │   │   │   │   ├── SearchHistoryEntry.kt
│       │   │   │   │   ├── TrackApp.kt
│       │   │   │   │   └── TrackAppRepositoryImpl.kt
│       │   │   │   ├── preferences/
│       │   │   │   │   └── SearchHistoryAppPreferences.kt
│       │   │   │   ├── storage/
│       │   │   │   │   ├── AppStorageLocator.kt
│       │   │   │   │   └── PlaylistCoverAppStorage.kt
│       │   │   │   └── utils/
│       │   │   │       └── CoverArtUrlHelper.kt
│       │   │   ├── domain/                           # Слой бизнес-логики
│       │   │   │   ├── api/
│       │   │   │   │   ├── PlaylistsAppRepository.kt
│       │   │   │   │   ├── SearchHistoryAppRepository.kt
│       │   │   │   │   ├── TracksAppRepository.kt
│       │   │   │   │   └── TrackSearchAppInteractor.kt
│       │   │   │   └── impl/
│       │   │   │       └── TrackSearchAppInteractorImpl.kt
│       │   │   └── ui/                               # Слой представления (Compose)
│       │   │       ├── activity/
│       │   │       │   └── PlaylistAppMainActivity.kt
│       │   │       ├── navigation/
│       │   │       │   ├── AppRoute.kt
│       │   │       │   ├── PlayerAppNavigationArgs.kt
│       │   │       │   └── PlaylistAppHost.kt
│       │   │       ├── main/
│       │   │       │   └── MainAppMenuScreen.kt
│       │   │       ├── search/
│       │   │       │   ├── SearchAppScreen.kt
│       │   │       │   ├── SearchAppState.kt
│       │   │       │   └── SearchAppViewModel.kt
│       │   │       ├── player/
│       │   │       │   ├── PlayerAppScreen.kt
│       │   │       │   └── PlayerAppViewModel.kt
│       │   │       ├── favorites/
│       │   │       │   └── FavoritesAppScreen.kt
│       │   │       ├── playlist/
│       │   │       │   ├── CreatePlaylistAppScreen.kt
│       │   │       │   ├── PlaylistAppScreen.kt
│       │   │       │   ├── PlaylistAppViewModel.kt
│       │   │       │   ├── PlaylistsAppScreen.kt
│       │   │       │   └── PlaylistsAppViewModel.kt
│       │   │       ├── settings/
│       │   │       │   └── SettingsAppScreen.kt
│       │   │       ├── theme/
│       │   │       │   ├── AppPalette.kt
│       │   │       │   ├── AppTypography.kt
│       │   │       │   ├── PlaylistAppTheme.kt
│       │   │       │   └── ThemeAppViewModel.kt
│       │   │       └── utils/
│       │   │           ├── AppGlyphIcon.kt
│       │   │           ├── AppTopBar.kt
│       │   │           └── MenuTileButtons.kt
│       │   └── res/
│       │       ├── drawable/               # Иконки и изображения UI
│       │       ├── mipmap-*/               # Иконка приложения
│       │       ├── values/
│       │       │   ├── colors.xml
│       │       │   ├── strings.xml
│       │       │   └── themes.xml
│       │       ├── values-ru/
│       │       │   └── strings.xml
│       │       └── xml/
│       │           ├── backup_rules.xml
│       │           └── data_extraction_rules.xml
│       ├── test/                           # Unit-тесты
│       │   └── java/com/practicum/playlistmaker/
│       │       └── ExampleUnitTest.kt
│       └── androidTest/                    # Инструментальные тесты
│           └── java/com/practicum/playlistmaker/
│               └── ExampleInstrumentedTest.kt
├── checklists/
│   └── main.md                             # Чеклист заданий
├── gradle/
│   ├── libs.versions.toml                  # Каталог версий зависимостей
│   └── wrapper/
│       ├── gradle-wrapper.jar
│       └── gradle-wrapper.properties
├── build.gradle.kts                        # Корневая конфигурация Gradle
├── settings.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
├── license
└── readme.md
```

Автор: **Островерхов Денис**, `denten2005@yandex.ru` (`strings.xml`).

## 🔄 Архитектурные особенности

- **Clean Architecture**: разделение на слои `data` / `domain` / `ui`
- **Repository Pattern**: абстракция источников данных
- **Unidirectional Data Flow**: состояние экрана управляется через `ViewModel` + `StateFlow`
- **Ручной DI**: `AppCreator` для простоты учебного проекта (без Hilt/Dagger)
- **Room с миграциями**: поддержка эволюции схемы БД

## 📝 Лицензия MIT

Проект создан в учебных целях в рамках программы Яндекс.Практикум
