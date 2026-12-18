# Домашняя кофейня

Приложение на Kotlin и Jetpack Compose помогает приготовить кофе в воронке. Выберите число порций, откройте подсказку к нужному шагу и отметьте его флажком. Для одной порции понадобится 15 г кофе и 250 г воды. В справочнике можно сравнить девять способов заваривания.

<p>
  <img src="screenshots/home.png" width="29%" alt="Рецепт на одну порцию">
  <img src="screenshots/detail.png" width="29%" alt="Как смолоть зерно">
  <img src="screenshots/guide.png" width="29%" alt="Способы заваривания">
</p>

## Запуск

Откройте корневую папку в Android Studio. Для сборки нужны JDK 17, Android SDK Platform 35 и Build Tools 34.0.0. После синхронизации Gradle выберите модуль app и устройство с Android 7.0 (API 24) или новее. Для первой загрузки зависимостей требуется интернет.

Для Linux и macOS выполните `./gradlew assembleDebug testDebugUnitTest`. В Windows PowerShell используйте `.\gradlew.bat assembleDebug testDebugUnitTest`.

## Модуль 3. Практические задания

| № | Сценарий | Реализация |
|---|---|---|
| 1 | Карточки с изображениями и прокруткой | [Guide.kt](app/src/main/java/ru/issa/module3/presentation/ui/screen/Guide.kt) · [Рисунки](app/src/main/res/drawable) |
| 2 | Палитра, формы и шрифт Commissioner | [Тема](app/src/main/java/ru/issa/module3/ui/theme) · [Шрифты](app/src/main/res/font) |
| 3 | Жизненный цикл Activity | [MainActivity.kt](app/src/main/java/ru/issa/module3/MainActivity.kt) · фильтр Logcat `tag:CoffeeActivity` |
| 4 | Расчёт ингредиентов и сохранение порций | [CoffeeViewModel.kt](app/src/main/java/ru/issa/module3/presentation/viewmodel/CoffeeViewModel.kt) · [Portions.kt](app/src/main/java/ru/issa/module3/presentation/ui/component/Portions.kt) |
| 5 | Рецепт, подробности и справочник | [CoffeeNav.kt](app/src/main/java/ru/issa/module3/navigation/CoffeeNav.kt) |
| 6 | Две панели при ширине от 600 dp | [Steps.kt](app/src/main/java/ru/issa/module3/presentation/ui/screen/Steps.kt) · [Пример](screenshots/wide.png) |
| 7 | Три шага из JSON, просмотр и смена статуса | [JSON](app/src/main/assets/todos.json) · [Data](app/src/main/java/ru/issa/module3/data) · [Domain](app/src/main/java/ru/issa/module3/domain) · [Presentation](app/src/main/java/ru/issa/module3/presentation) |
| 8 | Модульные проверки и сценарии Compose | [CoffeeRulesTest.kt](app/src/test/java/ru/issa/module3/CoffeeRulesTest.kt) · [CoffeeUiTest.kt](app/src/test/java/ru/issa/module3/CoffeeUiTest.kt) |

## Результаты сборки

- APK находится в `app/build/outputs/apk/debug/app-debug.apk`.
- Отчёт о четырёх модульных и шести интерфейсных тестах открывается из `app/build/reports/tests/testDebugUnitTest/index.html`.
- Тесты Robolectric с API 34 сохраняют снимки в `app/build/screens`. [Снимки проверенной версии](screenshots) включают компактную и двухпанельную компоновки.

При повороте экрана модель сохраняет флажки и число порций. После завершения процесса отметки снова загружаются из JSON. Число порций хранится в SavedStateHandle. Шрифт Commissioner распространяется по [лицензии OFL](OFL.txt).
