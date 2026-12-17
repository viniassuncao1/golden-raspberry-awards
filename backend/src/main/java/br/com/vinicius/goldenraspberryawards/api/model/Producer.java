package br.com.vinicius.goldenraspberryawards.api.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Getter
@NoArgsConstructor
@Entity
@Table(name = "TB_PRODUCER")
public class Producer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "COD_PRODUCER")
    private Long id;

    @Column(name = "NAME", nullable = false, unique = true)
    private String name;

    public Producer(String name) {
        this.name = name;
    }

}
