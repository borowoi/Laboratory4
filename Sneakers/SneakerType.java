package com.example.sneakers;

/**
 * Типы кроссовок.
 * Добавление нового типа не требует изменений в методах статистики —
 * они работают по значению getType().
 */
public enum SneakerType {
    FOOTBALL,
    BASKETBALL,
    RUNNING,
    CASUAL,
    TENNIS,
    HIKING,
    // при необходимости можно добавить новый тип, НЕ меняя методов подсчёта
    TRAIL
}
