Багатопотокова система управління замовленнями (Java 17, JPMS, Maven, Lombok, JavaFaker)

Модулі:
  shop.model        - Product, Electronics, Clothing (Lombok @Builder), Order<T extends Product>
  shop.storage      - OrderRepository (API); реалізація у закритому пакеті shop.storage.internal
  shop.processing   - OrderProcessor<T extends Product>, власні виключення; internal-пакет відкритий лише для shop.concurrency
  shop.concurrency  - OrderDispatcher (пул потоків, CompletableFuture, лічильники)
  shop.generator    - OrderFaker (JavaFaker)
  shop.app          - Main

Збірка і запуск:
  mvn clean package
  ./run.sh   (Windows: run.bat)
Або відкрийте в IntelliJ IDEA як Maven-проєкт (Java 17+) і запустіть shop.app.Main.
