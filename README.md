# QA Automation Tests

Проект автоматизации тестирования мобильного приложения и веб-версии Wikipedia с использованием Java, Selenium, Appium и TestNG

- ## Технологии

- Java 17
- Maven
- Selenium 4.25.0
- Appium Java Client 9.3.0
- TestNG 7.10.2
- WebDriverManager 5.9.2
- Maven Surefire Plugin 3.5.0
- Page Object Model (POM)

## Структура проекта

- `pages/web` - Page Object классы веб-версии.
- `pages/mobile` - Page Object классы мобильного приложения.
- `tests/web` - веб-тесты.
- `tests/mobile` - мобильные тесты.
- `utils` - утилитарные классы, включая ConfigReader.
- `src/test/resources` - файл конфигурации `config.properties` и тест-сьюты.

## Покрываемые сценарии

**Web:**
- Открытие главной страницы: отображение логотипа и наличие ссылок навигации
- Поиск статей и проверка непустого заголовка первого результата
- Открытие первой статьи из результатов поиска и сверка заголовка с результатом поиска
- Переход к случайной статье
- Переключение на английскую версию Wikipedia

![web-result](/image/web-result.png)


**Mobile:**
- Проверка отображения главной страницы (подзаголовок Featured article)
- Проверка наличия пунктов меню More (Games, Places, Settings, Donate)
- Поиск статьи по ключевому слову
- Открытие первой статьи из результатов поиска

![mobile-result](/image/mobile-result.png)

## Требуемое окружение

- JDK 17
- Maven 3.8+
- Google Chrome (актуальная версия)
- Android Studio + Android-эмулятор
- Appium Server с драйвером UiAutomator2
- APK Wikipedia (например, `wikipedia-50624-r-2026-12-11.apk`)

Проверено на:
- Windows 10/11, JDK 17, Maven 3.9.x
- Google Chrome 158.0.8127.108
- Android-эмулятор (Pixel 6, API 34), Appium Server 2.x, UiAutomator2

## Настройка и запуск

> ❗ Мобильные тесты требуют запущенного Android-эмулятора и Appium Server! Веб-тесты требуют установленного Chrome!

1. Установить JDK 17 и Maven.
2. Установить Google Chrome.
3. Для мобильных тестов установить Android Studio, настроить эмулятор и Appium с драйвером UiAutomator2.
4. Скачать APK мобильного приложения (я ставила wikipedia-50624-r-2026-12-11.apk) и поставить его на эмулятор.
```bash
adb install <путь_к_файлу>:/wikipedia-50624-r-2026-12-11.apk 
```

> ❗ Внимание! Перед запуском мобильных тестов, пожалуйста, войдите один раз в приложение и скипните гайд-обучение, чтобы попасть на нормальные страницы! Иначе тесты упадут

5. Запустить Appium Server.
```bash
appium
```
6. Проверить параметры в `src/test/resources/config.properties` и отредактировать при надобности.
7. Запустить тесты для веб-приложения:

```bash
mvn test -Pweb
```
8. Запустить тесты для мобильного приложения:

```bash
mvn test -Pmobile
```

## Конфигурация

Параметры браузера, Appium и Android-устройства задаются в `config.properties`.
