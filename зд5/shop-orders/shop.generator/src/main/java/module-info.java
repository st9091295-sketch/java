/** Модуль генерації тестових даних за допомогою JavaFaker. */
module shop.generator {
    requires transitive shop.model;
    requires javafaker;               // JavaFaker — automatic module (ім'я береться з javafaker-1.0.2.jar)
    exports shop.generator;
}
