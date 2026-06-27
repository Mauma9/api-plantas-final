package br.com.treinamento.apiplantas.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

@Entity
@Table(name = "tb_tratamentos")
@Getter
@Setter
public class Tratamentos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "descricao", length = 150, nullable = false)
    private String descricao;

    @Column(name = "custo", precision = 12, scale = 2, nullable = false)
    private BigDecimal custo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_planta", nullable = false)
    private Plantas planta;
}
