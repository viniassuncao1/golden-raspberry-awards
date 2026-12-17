package br.com.vinicius.goldenraspberryawards.api.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "TB_MOVIE")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "COD_MOVIE")
    private Long id;

    @Column(name = "RELEASE_YEAR", nullable = false)
    private Integer releaseYear;

    @Column(name = "TITLE", nullable = false)
    private String title;

    @Column(name = "STUDIOS")
    private String studios;

    @Column(name = "WINNER", nullable = false)
    private boolean winner;

    @ManyToMany
    @JoinTable(
            name = "TB_MOVIE_PRODUCER",
            joinColumns = @JoinColumn(name = "COD_MOVIE"),
            inverseJoinColumns = @JoinColumn(name = "COD_PRODUCER")
    )
    private Set<Producer> producers = new HashSet<>();

    public Movie(Integer releaseYear, String title, String studios, boolean winner, Set<Producer> producers) {
        this.releaseYear = releaseYear;
        this.title = title;
        this.studios = studios;
        this.winner = winner;
        this.producers = producers;
    }

}
