package br.com.vinicius.goldenraspberryawards.api.dto;

public record ProducerIntervalDTO(String producer, Integer interval, Integer previousWin, Integer followingWin) {

}