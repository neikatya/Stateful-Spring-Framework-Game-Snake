package ru.neikatya.gamesnake;

import jakarta.persistence.*;

import java.util.*;

@Entity
@Table(name = "fields", uniqueConstraints = {
    @UniqueConstraint(columnNames = "in_game", name = "unique_in_game_field")
})
public class Field {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "snake_on_field_id", referencedColumnName = "id")
    private SnakeOnField snakeOnField;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "field_id")
    private List<AppleOnField> applesOnField = new ArrayList<>();

    @Column(name = "size", nullable = false)
    private int size = 20;

    @Column(name = "in_game", nullable = false, unique = true)
    private boolean inGame;

    // Конструктор по умолчанию для JPA
    public Field() {
    }

    public Field(Snake snake, int size) {
        this.size = size;
        this.applesOnField = new ArrayList<>();

        // Создаем начальные координаты для змеи
        List<Coordinates> initialSnakeCoordinates = new ArrayList<>();
        for (int i = 0; i < snake.getLength(); i++) {
            initialSnakeCoordinates.add(new Coordinates(size / 2, size / 2));
        }

        this.snakeOnField = new SnakeOnField(initialSnakeCoordinates, snake);
        addApple(generateAppleCoordinates(), generateApple());
        this.inGame = true;
    }

    // Фабричный метод для создания нового игрового поля
    public static Field createNewGame(int size) {
        Snake snake = Snake.createNew();
        return new Field(snake, size);
    }

    @PrePersist
    @PreUpdate
    public void validateSingleInGameField() {
        if (inGame) {
            // Эта проверка будет выполняться перед сохранением/обновлением
            // Дополнительную логику нужно реализовать в сервисе
        }
    }

    // Геттеры и сеттеры
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Snake getSnake() {
        return snakeOnField != null ? snakeOnField.getSnake() : null;
    }

    public void moveSnake() {
        Vector move = snakeOnField.getSnake().move();
        Coordinates head = snakeOnField.getCoordinates().get(0);
        Coordinates newHead = new Coordinates(head.getX() + move.x(), head.getY() + move.y());

        checkBorder(newHead);
        checkTail(newHead);

        // Проверяем столкновение с яблоком
        Optional<AppleOnField> appleInNewCoordinates = applesOnField.stream()
                .filter(appleOnField -> appleOnField.getCoordinates().equals(newHead))
                .findFirst();

        if (appleInNewCoordinates.isPresent()) {
            snakeOnField.getSnake().eating(appleInNewCoordinates.get().getApple());
            applesOnField.remove(appleInNewCoordinates.get());
            addApple(generateAppleCoordinates(), generateApple());
        }

        // Обновляем координаты змеи
        List<Coordinates> currentCoordinates = new ArrayList<>(snakeOnField.getCoordinates());
        currentCoordinates.add(0, newHead);

        // Удаляем лишние координаты хвоста
        while (snakeOnField.getSnake().getLength() < currentCoordinates.size()) {
            currentCoordinates.remove(currentCoordinates.size() - 1);
        }

        snakeOnField.setCoordinates(currentCoordinates);
    }

    public void checkBorder(Coordinates coordinates) {
        if (coordinates.getX() < 0 || coordinates.getY() < 0 ||
            coordinates.getX() >= size || coordinates.getY() >= size) {
            endGame();
            throw new RuntimeException("Выход за границу поля");
        }
    }

    public void checkTail(Coordinates coordinates) {
        if (snakeOnField.getCoordinates().contains(coordinates)) {
            endGame();
            throw new RuntimeException("Врезание в хвост");
        }
    }

    public void addApple(Coordinates coordinates, Apple apple) {
        applesOnField.add(new AppleOnField(coordinates, apple));
    }

    public Coordinates generateAppleCoordinates() {
        Random random = new Random();
        Coordinates appleCoordinates;
        int attempts = 0;
        int maxAttempts = 100;

        do {
            appleCoordinates = new Coordinates(random.nextInt(size), random.nextInt(size));
            attempts++;
            if (attempts > maxAttempts) {
                throw new RuntimeException("Не удалось найти свободную позицию для яблока");
            }
        } while (snakeOnField.getCoordinates().contains(appleCoordinates));

        return appleCoordinates;
    }

    public Apple generateApple() {
        return Apple.createRandom();
    }

    public List<Coordinates> getAppleCoordinates() {
        return applesOnField.stream()
                .map(AppleOnField::getCoordinates)
                .toList();
    }

    public List<AppleOnField> getApplesOnField() {
        return new ArrayList<>(applesOnField);
    }

    public void setApplesOnField(List<AppleOnField> applesOnField) {
        this.applesOnField = applesOnField;
    }

    public List<Coordinates> getSnakeCoordinates() {
        return snakeOnField != null ? snakeOnField.getCoordinates() : new ArrayList<>();
    }

    public SnakeOnField getSnakeOnField() {
        return snakeOnField;
    }

    public void setSnakeOnField(SnakeOnField snakeOnField) {
        this.snakeOnField = snakeOnField;
    }

    public boolean isInGame() {
        return inGame;
    }

    public void setInGame(boolean inGame) {
        this.inGame = inGame;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public void endGame() {
        this.inGame = false;
    }
}
