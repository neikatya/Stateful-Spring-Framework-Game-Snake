package ru.neikatya.gamesnake;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "snakes")
public class Snake {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "head_id", referencedColumnName = "id")
    private Head head;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "tail_id", referencedColumnName = "id")
    private Tail tail;

    @Column(name = "step_length", nullable = false)
    private final int stepLength = 1;

    // Конструктор по умолчанию для JPA
    public Snake() {
    }

    public Snake(Head head, Tail tail) {
        this.head = head;
        this.tail = tail;
    }

    // Конструктор для создания новой змеи
    public static Snake createNew() {
        Head head = new Head(Direction.LEFT);
        Tail tail = new Tail(0);
        return new Snake(head, tail);
    }

    public UUID getId() {
        return id;
    }

    public Vector move() {
        Vector vector = null;
        if (head.getDirection() == Direction.RIGHT) {
            vector = new Vector(stepLength, 0);
        }
        if (head.getDirection() == Direction.LEFT) {
            vector = new Vector(-1 * stepLength, 0);
        }
        if (head.getDirection() == Direction.UP) {
            vector = new Vector(0, -1 * stepLength);
        }
        if (head.getDirection() == Direction.DOWN) {
            vector = new Vector(0, stepLength);
        }
        return vector;
    }

    public int getLength() {
        return tail.getLength() + 1;
    }

    public void eating(Apple apple) {
        tail.increase(apple.getSatiety());
    }

    public void turnTo(Direction direction) {
        Direction currDirection = head.getDirection();
        Side sideForHeadTurn = selectSideForHeadTurn(currDirection, direction);

        switch (sideForHeadTurn) {
            case RIGHT -> head.turnRight();
            case LEFT -> head.turnLeft();
        }
    }

    private Side selectSideForHeadTurn(Direction from, Direction to) {
        int distanceBetweenDirectionsLeft = modN(to.getIndex() - from.getIndex(), 4);
        int distanceBetweenDirectionsRight = modN(from.getIndex() - to.getIndex(), 4);
        if (distanceBetweenDirectionsLeft % 2 == 0) {
            throw new IllegalStateException();
        }
        if (distanceBetweenDirectionsLeft <= distanceBetweenDirectionsRight) {
            return Side.RIGHT;
        } else {
            return Side.LEFT;
        }
    }

    private int modN(int number, int n) {
        while (number < 0) number += n;
        return number % n;
    }

    private enum Side {
        LEFT,
        RIGHT
    }

    // Геттеры и сеттеры
    public Head getHead() {
        return head;
    }

    public void setHead(Head head) {
        this.head = head;
    }

    public Tail getTail() {
        return tail;
    }

    public void setTail(Tail tail) {
        this.tail = tail;
    }

    public int getStepLength() {
        return stepLength;
    }

    public void setId(UUID id) {
        this.id = id;
    }
}

