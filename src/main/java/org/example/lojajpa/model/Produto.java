package org.example.lojajpa.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "TBPRODUTOS")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Preencha o nome do produto!")
    private String nome;

    @NotNull(message = "Preencha um preço para o produto!")
    @Positive(message = "Preço precisa ser positivo!")
    private Double preco;

    private Integer quantidade;

    public Produto(){}

}
