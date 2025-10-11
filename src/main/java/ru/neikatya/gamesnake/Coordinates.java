package ru.neikatya.gamesnake;

import jakarta.persistence.*;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "coordinates")
public class Coordinates {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(name = "x_coordinate", nullable = false)
    private final int x;

    @Column(name = "y_coordinate", nullable = false)
    private final int y;

    // Конструктор по умолчанию для JPA
    protected Coordinates() {
        this.x = 0;
        this.y = 0;
    }

    public Coordinates(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Геттеры
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public UUID getId() {
        return id;
    }

    // Сеттер только для ID (поля x и y остаются final)
    public void setId(UUID id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Coordinates that = (Coordinates) o;
        return x == that.x && y == that.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    // Дополнительные полезные методы
    public Coordinates add(Vector vector) {
        return new Coordinates(this.x + vector.x(), this.y + vector.y());
    }

    public Coordinates subtract(Vector vector) {
        return new Coordinates(this.x - vector.x(), this.y - vector.y());
    }

    @Override
    public String toString() {
        return "Coordinates{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }
}
