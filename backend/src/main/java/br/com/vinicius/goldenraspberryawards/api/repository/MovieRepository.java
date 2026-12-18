package br.com.vinicius.goldenraspberryawards.api.repository;

import br.com.vinicius.goldenraspberryawards.api.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Long> {

    interface VitoriaView {
        String getProducer();
        Integer getReleaseYear();
    }

    @Query(value = """
            SELECT
                p.NAME         AS producer,
                m.RELEASE_YEAR AS releaseYear
            FROM TB_MOVIE m
            JOIN TB_MOVIE_PRODUCER mp ON mp.COD_MOVIE = m.COD_MOVIE
            JOIN TB_PRODUCER p        ON p.COD_PRODUCER = mp.COD_PRODUCER
            WHERE m.WINNER = TRUE
            ORDER BY p.NAME, m.RELEASE_YEAR
            """, nativeQuery = true)
    List<VitoriaView> buscarVitorias();
}