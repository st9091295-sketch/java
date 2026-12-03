/** Модуль керування потоками та синхронізації. */
module shop.concurrency {
    requires transitive shop.model;
    requires transitive shop.processing;   // отримує доступ і до кваліфіковано експортованого internal-пакета
    exports shop.concurrency;
}
