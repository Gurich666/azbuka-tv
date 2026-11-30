# Азбука и Цифры — Android TV приложение для детей 4 лет

Обучающее офлайн-приложение для изучения русских букв и цифр.
Без рекламы, без интернета, без встроенных покупок, без аналитики, без сбора данных.

## Технологии
- Kotlin
- Jetpack Compose (UI работает на Android TV, управление D-pad / геймпадом)
- Android DataStore Preferences (прогресс и настройки)
- Android TextToSpeech (русский, женский голос по возможности)
- minSdk 24, targetSdk 35, compileSdk 35

## Структура
```
azbuka-tv/
├── settings.gradle.kts
├── build.gradle.kts
├── gradle.properties
├── gradle/wrapper/gradle-wrapper.properties
└── app/
    ├── build.gradle.kts
    └── src/main/
        ├── AndroidManifest.xml
        ├── res/ (строки, цвета, тема, иконка, баннер)
        └── java/com/kids/azbuka/
            ├── MainActivity.kt, KidsTvApp.kt, AppContainer.kt
            ├── model/   (Letter, NumberItem, GameQuestion, WordPuzzleItem, …)
            ├── data/    (LettersRepository, NumbersRepository, WordPuzzleRepository, …)
            ├── storage/ (SettingsRepository, ProgressRepository)
            ├── audio/   (VoicePlayer, TtsVoicePlayer, SoundEffects, Phrases)
            ├── input/   (InputCommand, RemoteCommand, AppInputController)
            ├── theme/   (Theme, Background)
            ├── navigation/ (AppNavigation)
            └── ui/ (components/ и screens/)
```

## Как запустить (пошагово, для новичка)

### 1. Установите Android Studio
1. Откройте в браузере https://developer.android.com/studio
2. Нажмите **Download Android Studio** и скачайте установщик для Windows.
3. Запустите установщик, нажимайте **Next** (по умолчанию), в конце **Finish**.
4. При первом запуске выберите **Standard** (стандартная установка), дождитесь загрузки SDK.

### 2. Перенесите проект в папку без кириллицы
Путь `D:\ИИ\...` содержит кириллицу — это может мешать сборке.
1. Создайте папку, например `C:\Projects\azbuka-tv`.
2. Скопируйте туда ВСЁ содержимое папки `azbuka-tv` (файлы `settings.gradle.kts`, папку `app` и т.д.).

### 3. Откройте проект
1. Запустите Android Studio.
2. Выберите **Open** и укажите папку `C:\Projects\azbuka-tv`.
3. Дождитесь, пока Gradle выполнит синхронизацию (первый раз — несколько минут, нужен интернет для загрузки зависимостей).

### 4. Создайте эмулятор Android TV
1. Откройте **Device Manager** (значок телефона справа) или меню **Tools → Device Manager**.
2. Нажмите **Create device**.
3. В категории **TV** выберите устройство, например **Google TV (1080p)** или **Android TV (1080p)**.
4. Выберите образ системы (System Image) — рекомендуется API 30+ (например **API 34**), нажмите **Download**, затем **Next → Finish**.
5. Нажмите **▶** рядом с созданным устройством, чтобы запустить эмулятор.

### 5. Запустите приложение
1. В верхней панели Android Studio убедитесь, что выбрано ваше TV-устройство.
2. Нажмите зелёную кнопку **Run** (▶).
3. Приложение установится и запустится на эмуляторе.

### 6. Проверьте результат
- Навигация: стрелки клавиатуры = пульт, **Enter** = ОК, **Esc** = Назад.
- Первая карточка на главном экране должна быть подсвечена (фокус).
- Откройте «Учить буквы» → выберите букву → услышите озвучку.
- Вернитесь, откройте «Игры» → «Собери слово»: выбирайте буквы кнопкой Enter.
- «Родителям»: нажмите и удерживайте Enter 3 секунды.

## Генерация PNG-иконок (необязательно)
По умолчанию иконка и баннер — это векторные файлы (работают офлайн, без картинок).
Если хотите растровые PNG, выполните (нужен Python + Pillow):
```
python tools/gen_assets.py
```
