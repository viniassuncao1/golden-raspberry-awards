package br.com.vinicius.goldenraspberryawards.api.controller;

import br.com.vinicius.goldenraspberryawards.api.dto.ProducerIntervalResponseDTO;
import br.com.vinicius.goldenraspberryawards.api.service.ProducerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/producers")
@RequiredArgsConstructor
public class ProducerController {

    private final ProducerService producerService;

    @GetMapping("/award-intervals")
    public ResponseEntity<ProducerIntervalResponseDTO> buscarIntervalos() {
        return ResponseEntity.ok(producerService.calcularIntervalos());
    }
}