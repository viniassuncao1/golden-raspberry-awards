package br.com.vinicius.goldenraspberryawards.api.service;

import br.com.vinicius.goldenraspberryawards.api.model.Movie;
import br.com.vinicius.goldenraspberryawards.api.model.Producer;
import br.com.vinicius.goldenraspberryawards.api.repository.MovieRepository;
import br.com.vinicius.goldenraspberryawards.api.repository.ProducerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;
    private final ProducerRepository producerRepository;

    @Transactional
    public void importarFilmes(Resource arquivoCsv) throws IOException {
        arquivoCsv.getContentAsString(StandardCharsets.UTF_8)
                .lines()
                .skip(1)
                .filter(linha -> !linha.isBlank())
                .forEach(linha -> movieRepository.save(montarFilme(linha)));
    }

    private Movie montarFilme(String linha) {
        String[] colunas = linha.split(";", -1);

        Integer year = Integer.valueOf(colunas[0].trim());
        String title = colunas[1].trim();
        String studios = colunas[2].trim();
        Set<Producer> producers = buscarOuCriarProdutores(colunas[3]);
        boolean winner = "yes".equalsIgnoreCase(colunas[4].trim());

        return new Movie(year, title, studios, winner, producers);
    }

    private Set<Producer> buscarOuCriarProdutores(String nomes) {
        Set<Producer> producers = new HashSet<>();

        for (String nome : nomes.replace(" and ", ",").split(",")) {
            if (!nome.isBlank()) {
                String nomeLimpo = nome.trim();
                Producer producer = producerRepository.findByName(nomeLimpo)
                        .orElseGet(() -> producerRepository.save(new Producer(nomeLimpo)));
                producers.add(producer);
            }
        }
        return producers;
    }
}
