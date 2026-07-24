package com.getinfo.contratos.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Entity
@Data
public class Empresa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome da empresa é obrigatório")
    private String nome;
    
    @NotBlank(message = "O CNPJ é obrigatório")
    private String cnpj;
    
    private String endereco;

}
