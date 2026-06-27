package br.com.treinamento.apiplantas.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tb_plantas")
@Getter
@Setter
public class Plantas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_comum", length = 80, nullable = false)
    private String nomeComum;

    @Column(name = "nome_cientifico", length = 100, nullable = false)
    private String nomeCientifico;
}


