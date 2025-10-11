package ru.neikatya.gamesnake;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "tails")
public class Tail {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(name = "length", nullable = false)
    private int length;

    // Конструктор по умолчанию для JPA
    public Tail() {
    }

    public Tail(int length) {
        this.length = length;
    }

    public void increase(int increase) {
        try {
            if (increase <= 0) {
                throw new IllegalArgumentException("Значение increase должно быть положительным: " + increase);
            }
            length += increase;
        } catch (IllegalArgumentException e) {
            System.err.println("Ошибка увеличения длины: " + e.getMessage());
        }
    }

    // Геттеры и сеттеры
    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public UUID getId() {
        return id;
    }

    // Сеттер для ID обычно не нужен, но JPA требует его наличие
    public void setId(UUID id) {
        this.id = id;
    }
}
