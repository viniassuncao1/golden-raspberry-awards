package br.com.vinicius.goldenraspberryawards.api.repository;

import br.com.vinicius.goldenraspberryawards.api.model.Producer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProducerRepository extends JpaRepository<Producer, Long> {

    Optional<Producer> findByName(String name);
}