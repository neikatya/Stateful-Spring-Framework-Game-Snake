package ru.neikatya.gamesnake;

import org.springframework.stereotype.Service;

@Service
public class SnakeService {
    private final FieldRepository fieldRepository;

    public SnakeService(FieldRepository fieldRepository){
        this.fieldRepository = fieldRepository;
    }

    public void turnTo(Direction direction){
        fieldRepository.findInGameField().getSnake().turnTo(direction);
    }

    public Snake getSnake() {
        return fieldRepository.findInGameField().getSnake();
    }
}
