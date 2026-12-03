Фінансовий аналізатор (Практична 2)

Структура: src/main/java (код), src/test/java (JUnit 5 тести), data/pr2.csv (локальна копія прикладу).

Запуск (IntelliJ IDEA): відкрийте папку як Maven-проєкт, запустіть Main.
Вручну:  javac -encoding UTF-8 -d out src/main/java/*.java
         java -cp out Main data/pr2.csv      (або без аргументу — читає URL із завдання)
Тести:   mvn test
