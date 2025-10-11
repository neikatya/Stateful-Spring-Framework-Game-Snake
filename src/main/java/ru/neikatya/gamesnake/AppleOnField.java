package ru.neikatya.gamesnake;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "apples_on_field")
public class AppleOnField {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "coordinates_id", referencedColumnName = "id")
    private Coordinates coordinates;

    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "apple_id", referencedColumnName = "id")
    private Apple apple;

    // Конструктор по умолчанию для JPA
    public AppleOnField() {
    }

    public AppleOnField(Coordinates coordinates, Apple apple) {
        this.coordinates = coordinates;
        this.apple = apple;
    }

    // Фабричный метод для создания яблока на поле со случайной сытностью
    public static AppleOnField createRandomAt(Coordinates coordinates) {
        Apple apple = Apple.createRandom();
        return new AppleOnField(coordinates, apple);
    }

    // Фабричный метод для создания яблока на поле с указанной сытностью
    public static AppleOnField createAt(Coordinates coordinates, int satiety) {
        Apple apple = new Apple(satiety);
        return new AppleOnField(coordinates, apple);
    }

    // Геттеры и сеттеры
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Coordinates getCoordinates() {
        return coordinates;
    }

    public void setCoordinates(Coordinates coordinates) {
        this.coordinates = coordinates;
    }

    public Apple getApple() {
        return apple;
    }

    public void setApple(Apple apple) {
        this.apple = apple;
    }

    // Вспомогательные методы
    public int getX() {
        return coordinates != null ? coordinates.getX() : -1;
    }

    public int getY() {
        return coordinates != null ? coordinates.getY() : -1;
    }

    public int getSatiety() {
        return apple != null ? apple.getSatiety() : 0;
    }

    @Override
    public String toString() {
        return "AppleOnField{" +
                "id=" + id +
                ", coordinates=" + coordinates +
                ", apple=" + apple +
                '}';
    }
}

