# Лабораторная работа № 10. Графические приложения на JavaFX

## **Автор:** Пустозёрова Александра Дмитриевна
## **Группа:** ФИТ-251

## Задания

1. **Калькулятор** — вещественные числа (положительные и отрицательные), четыре арифметические операции, последовательное выполнение действий, ввод с экранных кнопок и с клавиатуры, защита от некорректной записи, сообщение об ошибке при делении на ноль.
2. **Геометрические фигуры** — рисование объектов из пакета `geometry2d` (взят из лабораторной № 3) на холсте со случайными положением, размером и цветом, перетаскивание левой кнопкой мыши, смена цвета правой кнопкой мыши, порядок наложения фигур.


## Структура проекта

```text
lab10-javafx/
├─ pom.xml
├─ README.md
└─ src/
   ├─ main/java/
   │  ├─ calculator/                    
   │  │  ├─ CalculatorApp.java
   │  │  └─ CalculatorController.java
   │  ├─ figures/                       
   │  │  ├─ FiguresApp.java
   │  │  └─ FiguresController.java
   │  ├─ geometry2d/                    
   │  │  ├─ Figure.java
   │  │  ├─ Circle.java
   │  │  └─ Rectangle.java
   │  └─ exceptions/
   │     └─ InvalidFigureException.java
   └─ main/resources/
      ├─ calculator/calculator.fxml
      └─ figures/figures.fxml
```

## Требования

- JDK 25 LTS;
- Maven 3.9+.

Для запуска через Maven отдельная установка JavaFX SDK не нужна: плагин `javafx-maven-plugin` подключает модули JavaFX прямо из Maven-зависимостей проекта.

## Сборка

Из корня проекта:

```bash
mvn package
```

## Запуск

Задание 1 — калькулятор:

```bash
mvn javafx:run "-Djavafx.mainClass=calculator.CalculatorApp"
```

Задание 2 — геометрические фигуры:

```bash
mvn javafx:run "-Djavafx.mainClass=figures.FiguresApp"
```
