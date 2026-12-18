package br.com.vinicius.goldenraspberryawards.api.service;

import br.com.vinicius.goldenraspberryawards.api.dto.ProducerIntervalDTO;
import br.com.vinicius.goldenraspberryawards.api.dto.ProducerIntervalResponseDTO;
import br.com.vinicius.goldenraspberryawards.api.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProducerService {

    private final MovieRepository movieRepository;


    public ProducerIntervalResponseDTO calcularIntervalos() {
        List<MovieRepository.VitoriaView> vitorias = movieRepository.buscarVitorias();
        List<ProducerIntervalDTO> intervalos = new ArrayList<>();

        for (int i = 1; i < vitorias.size(); i++) {
            MovieRepository.VitoriaView anterior = vitorias.get(i - 1);
            MovieRepository.VitoriaView atual = vitorias.get(i);

            if (atual.getProducer().equals(anterior.getProducer())) {
                intervalos.add(new ProducerIntervalDTO(
                        atual.getProducer(),
                        atual.getReleaseYear() - anterior.getReleaseYear(),
                        anterior.getReleaseYear(),
                        atual.getReleaseYear()
                ));
            }
        }

        if (intervalos.isEmpty()) {
            return new ProducerIntervalResponseDTO(List.of(), List.of());
        }

        int menor = intervalos.stream().mapToInt(intervalo -> intervalo.interval()).min().getAsInt();
        int maior = intervalos.stream().mapToInt(intervalo -> intervalo.interval()).max().getAsInt();

        List<ProducerIntervalDTO> min = intervalos.stream().filter(intervalo -> intervalo.interval() == menor).toList();
        List<ProducerIntervalDTO> max = intervalos.stream().filter(intervalo -> intervalo.interval() == maior).toList();

        return new ProducerIntervalResponseDTO(min, max);
    }
}