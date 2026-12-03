@echo off
rem Спочатку: mvn clean package
java -p shop.app\target\modules;shop.app\target\shop-app-1.0.jar -m shop.app/shop.app.Main
