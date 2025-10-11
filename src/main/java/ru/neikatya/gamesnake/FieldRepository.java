package ru.neikatya.gamesnake;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface FieldRepository extends JpaRepository<Field, UUID> {
    Optional<Field> findByInGameTrue();

    boolean existsByInGameTrue();

    List<Field> findBySize(int size);

    List<Field> findByInGameFalse();

    // Подсчет активных игр (должен быть 0 или 1)
    long countByInGameTrue();

}