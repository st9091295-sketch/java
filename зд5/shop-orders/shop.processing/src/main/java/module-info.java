/** Модуль обробки замовлень. */
module shop.processing {
    requires transitive shop.model;
    requires transitive shop.storage;

    exports shop.processing;
    // Кваліфікований експорт: внутрішній пакет бачить ЛИШЕ модуль shop.concurrency
    exports shop.processing.internal to shop.concurrency;
}
