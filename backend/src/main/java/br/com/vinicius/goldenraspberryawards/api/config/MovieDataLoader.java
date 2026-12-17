package br.com.vinicius.goldenraspberryawards.api.config;

import br.com.vinicius.goldenraspberryawards.api.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.io.IOException;


@Component
@RequiredArgsConstructor
public class MovieDataLoader implements ApplicationRunner {

    private final MovieService movieService;

    @Value("${movies.csv-path}")
    private Resource arquivoCsv;

    @Override
    public void run(ApplicationArguments args) throws IOException {
        movieService.importarFilmes(arquivoCsv);
    }
}
