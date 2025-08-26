package com.faculdade.doesangue_api.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.text.DecimalFormat;
import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "TIPOS_SANGUINEOS")
@Getter
@Setter

public class TipoSanguineo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_TIPO")
    private Long idTipoSanguineo;

    @Column(name = "TPO_ABO")
    private String tipoSanguineo;

    @Column(name = "FATOR_RH")
    private String fatorRh;

    @Column(name = "DESCRICAO_COMPLETA")
    private String descricaoCompleta;

    @Column(name = "PODE_DOAR_PARA")
    private String podeDoarPara;

    @Column(name = "PODE_RECEBER_DE")
    private String podeReceberDE;

    @Column(name = "PREVALENCIA_PERCENTUAL")
    private DecimalFormat prevalenciaPercentual;

    @Column(name = "Ativo")
    private Boolean ativo;

    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;

    @Column(name = "UPDATED_AT")
    private LocalDateTime updatedAt;
}
