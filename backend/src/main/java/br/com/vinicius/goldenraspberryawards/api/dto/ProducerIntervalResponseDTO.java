package br.com.vinicius.goldenraspberryawards.api.dto;

import java.util.List;

public record ProducerIntervalResponseDTO(List<ProducerIntervalDTO> min, List<ProducerIntervalDTO> max) {

}