package ru.neikatya.gamesnake;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FieldService {
    private final FieldRepository fieldRepository;

    public FieldService(FieldRepository fieldRepository) {
        this.fieldRepository = fieldRepository;
    }

    public List<Coordinates> getAppleCoordinates() {
        return   findInGameField().getAppleCoordinates();
    }

    public List<Coordinates> getSnakeCoordinates() {
        return findInGameField().getSnakeCoordinates();
    }

    public void moveSnake() {
        Field inGameField = findInGameField();
        try{
            inGameField.moveSnake();
        }
        catch (RuntimeException e){
            inGameField.endGame();
            throw e;
        } finally {
            fieldRepository.save(inGameField);
        }

    }

    public int getSIZE(){
        return findInGameField().getSize();
    }

    private Field findInGameField() {
        Optional<Field> alreadyInGameField = fieldRepository.findByInGameTrue();
        if (alreadyInGameField.isPresent()) {
            return alreadyInGameField.get();
        } else {
            Field newGame = Field.createNewGame(20);
            fieldRepository.save(newGame);
            return newGame;
        }
    }

}



