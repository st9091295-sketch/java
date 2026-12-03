/** Модуль зберігання замовлень. Реалізація прихована в непублічному пакеті internal. */
module shop.storage {
    requires transitive shop.model;     // типи Order/Product є частиною нашого API
    exports shop.storage;               // shop.storage.internal НЕ експортується
}
