package br.com.vinicius.goldenraspberryawards.api.repository;

import br.com.vinicius.goldenraspberryawards.api.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}