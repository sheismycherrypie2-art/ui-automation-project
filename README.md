# Автоматизированное UI-тестирование

Учебный проект на Java для автоматизации тестирования сайта [The Internet](https://the-internet.herokuapp.com/) и Android-приложения Wikipedia.

## Технологии

- Java 17+, Maven;
- Selenium WebDriver 4.50.0, TestNG 7.11.0;
- Appium Java Client 11.1.0, Appium Server, UiAutomator2;
- Page Object Model, явные ожидания, DataProvider.

## Тестовые сценарии

| Web (6 сценариев) | Android (4 сценария) |
|---|---|
| Навигация с главной страницы | Открытие поиска |
| Переключение чекбоксов | Поиск статьи |
| Выбор элемента списка | Изменение поискового запроса |
| Ввод чисел | Открытие статьи и проверка заголовка |
| Добавление и удаление элементов | — |
| Динамическая загрузка | — |

С учётом параметризации выполняются 9 веб-тестов и 5 мобильных тестов.

## Структура проекта

```text
src/test/
├── java/portfolio/
│   ├── config/       # Настройки
│   ├── drivers/      # Инициализация драйверов
│   ├── pages/        # Page Object и экраны Android
│   ├── tests/        # Веб- и мобильные тесты
│   └── utils/        # Диагностика ошибок
└── resources/       # config.properties и TestNG XML
```

## Подготовка окружения

Установить JDK 17 или 21, Maven и Google Chrome. Для Android дополнительно нужны Node.js 24 LTS, npm, Appium 3 и Android SDK.

Пример для Ubuntu / WSL 2:

```bash
sudo apt install openjdk-21-jdk maven
npm install -g appium@3
appium driver install uiautomator2
```

Node.js и npm должны быть установлены в пользовательском окружении (например, через NVM).
Установить [Android SDK Command-line Tools](https://developer.android.com/studio#command-line-tools-only), задать JAVA_HOME и ANDROID_HOME, добавить в PATH каталоги cmdline-tools/latest/bin, platform-tools и emulator.

```bash
sdkmanager --licenses
sdkmanager "platform-tools" "platforms;android-35" "build-tools;35.0.0" "emulator" "system-images;android-35;google_apis;x86_64"
avdmanager create avd -n QA_API_35 -k "system-images;android-35;google_apis;x86_64"
appium driver doctor uiautomator2
```

В каталоге проекта (где находится pom.xml) проверить компиляцию:

```bash
mvn clean test-compile
```

## Запуск тестов

### Веб-тесты

```bash
mvn clean test -Pweb -Dweb.headless=true
```

Selenium Manager автоматически подбирает драйвер браузера. По умолчанию используется Chrome.

### Мобильные тесты

1. Запустить Android-эмулятор в отдельном терминале:

   ```bash
   emulator -avd QA_API_35 -accel on -gpu software
   ```

2. Скачать официальный APK [Wikipedia](https://releases.wikimedia.org/mobile/android/wikipedia/stable/), установить его и завершить первоначальную настройку приложения. Основной язык поиска — английский.

   ```bash
   adb devices -l
   adb install -r wikipedia.apk
   ```

3. Запустить Appium Server в отдельном терминале:

   ```bash
   appium --address 127.0.0.1 --port 4723
   ```

4. Запустить мобильные тесты из каталога проекта (при необходимости заменить UDID):

   ```bash
   mvn clean test -Pmobile -Dmobile.udid=emulator-5554
   ```

### Все тесты

```bash
mvn clean test -Pall -Dweb.headless=true -Dmobile.udid=emulator-5554
```

Параметры запуска задаются в src/test/resources/config.properties или через флаги JVM -D.

## Результаты тестирования

Окружение: Ubuntu 24.04.3 LTS (WSL 2), OpenJDK 21, Maven 3.8.7, Appium 3.9.1, UiAutomator2 8.7.3, Android API 35 (эмулятор QA_API_35, KVM).

Фактические результаты от 27.12.2026:

| Набор | Запущено | Пройдено | Ошибок | Пропущено |
|---|---:|---:|---:|---:|
| Mobile | 5 | 5 | 0 | 0 |
| Web + Mobile | 14 | 14 | 0 | 0 |

Оба запуска завершились с BUILD SUCCESS. Отчёты TestNG / Maven Surefire находятся в target/surefire-reports/, артефакты ошибок — в target/failure-artifacts/.
