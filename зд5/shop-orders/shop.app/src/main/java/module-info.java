/** Точка входу: збирає всі модулі разом. */
module shop.app {
    requires shop.model;
    requires shop.storage;
    requires shop.processing;
    requires shop.concurrency;
    requires shop.generator;
}
