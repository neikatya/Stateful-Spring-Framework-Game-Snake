package ru.neikatya.gamesnake;

import jakarta.persistence.*;
import java.util.Objects;
import java.util.Random;
import java.util.UUID;

@Entity
@Table(name = "apples")
public class Apple {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(name = "satiety", nullable = false)
    private final int satiety;

    // Конструктор по умолчанию для JPA
    protected Apple() {
        this.satiety = 1; // значение по умолчанию
    }

    public Apple(int satiety) {
        this.satiety = satiety;
    }

    // Конструктор для создания яблока со случайной сытностью
    public static Apple createRandom() {
        int randomSatiety = new Random().nextInt(3) + 1;
        return new Apple(randomSatiety);
    }

    // Геттеры
    public int getSatiety() {
        return satiety;
    }

    public UUID getId() {
        return id;
    }

    // Сеттеры (только для изменяемых полей)
    public void setId(UUID id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Apple apple = (Apple) o;
        return satiety == apple.satiety && Objects.equals(id, apple.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(satiety, id);
    }

    @Override
    public String toString() {
        return "Apple{" +
                "id=" + id +
                ", satiety=" + satiety +
                '}';
    }
}