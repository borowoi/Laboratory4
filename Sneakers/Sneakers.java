package com.example.sneakers;

/**
 * Базовый класс для кроссовок.
 * Содержит приватный внутренний класс Producer.
 */
public abstract class Sneakers {
    private final String name;
    private final double cost;
    private final SneakerType type;
    private final Producer producer; // приватная композиция

    /**
     * Приватный вложенный класс производителя.
     * По условию — приватный внутренний класс.
     */
    private static final class Producer {
        private final String name;
        private final String country;

        private Producer(String name, String country) {
            this.name = name;
            this.country = country;
        }

        private String getName() { return name; }
        private String getCountry() { return country; }
    }

    /**
     * Конструктор для базовых данных кроссовок.
     * @param name название
     * @param cost стоимость
     * @param type тип (enum)
     * @param producerName имя производителя
     * @param producerCountry страна производителя
     */
    protected Sneakers(String name, double cost, SneakerType type, String producerName, String producerCountry) {
        this.name = name;
        this.cost = cost;
        this.type = type;
        this.producer = new Producer(producerName, producerCountry);
    }

    /** Возвращает название кроссовок. */
    public String getName() { return name; }

    /** Возвращает стоимость. */
    public double getCost() { return cost; }

    /** Возвращает тип кроссовок. */
    public SneakerType getType() { return type; }

    /** Возвращает имя производителя (Producer — приватный класс, поэтому даём публичный доступ к имени). */
    public String getProducerName() { return producer.getName(); }

    /** Возвращает страну производителя. */
    public String getProducerCountry() { return producer.getCountry(); }

    @Override
    public String toString() {
        return String.format("%s{name='%s', cost=%.2f, type=%s, producer=%s(%s)}",
                this.getClass().getSimpleName(), name, cost, type, getProducerName(), getProducerCountry());
    }
}
