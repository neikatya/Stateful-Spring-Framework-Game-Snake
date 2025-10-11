package ru.neikatya.gamesnake;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "snakes_on_field")
public class SnakeOnField {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "snake_id", referencedColumnName = "id")
    private Snake snake;

    @ElementCollection
    @CollectionTable(
        name = "snake_coordinates",
        joinColumns = @JoinColumn(name = "snake_on_field_id")
    )
    @OrderColumn(name = "coordinate_order") // для сохранения порядка
    @Column(name = "coordinate_id")
    private List<UUID> coordinateIds = new ArrayList<>();

    @Transient
    private List<Coordinates> coordinates = new ArrayList<>();

    // Конструктор по умолчанию для JPA
    public SnakeOnField() {
    }

    public SnakeOnField(List<Coordinates> coordinates, Snake snake) {
        this.coordinates = new ArrayList<>(coordinates);
        this.snake = snake;
        // Сохраняем ID координат для связи
        for (Coordinates coord : coordinates) {
            this.coordinateIds.add(coord.getId());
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
        return snake;
    }

    public void setSnake(Snake snake) {
        this.snake = snake;
    }

    // Метод для получения координат (загружаются отдельно)
    public List<Coordinates> getCoordinates() {
        return new ArrayList<>(coordinates);
    }

    public void setCoordinates(List<Coordinates> coordinates) {
        this.coordinates = new ArrayList<>(coordinates);
        this.coordinateIds.clear();
        for (Coordinates coord : coordinates) {
            this.coordinateIds.add(coord.getId());
        }
    }

    // Методы для работы с координатами
    public void addCoordinate(Coordinates coordinate) {
        this.coordinates.add(coordinate);
        this.coordinateIds.add(coordinate.getId());
    }

    public void removeLastCoordinate() {
        if (!coordinates.isEmpty()) {
            coordinates.remove(coordinates.size() - 1);
            coordinateIds.remove(coordinateIds.size() - 1);
        }
    }

    public Coordinates getHeadCoordinate() {
        return coordinates.isEmpty() ? null : coordinates.get(0);
    }

    public Coordinates getTailCoordinate() {
        return coordinates.isEmpty() ? null : coordinates.get(coordinates.size() - 1);
    }

    public int getSize() {
        return coordinates.size();
    }

    // Геттер для ID координат (используется JPA)
    public List<UUID> getCoordinateIds() {
        return coordinateIds;
    }

    public void setCoordinateIds(List<UUID> coordinateIds) {
        this.coordinateIds = coordinateIds;
    }
}
