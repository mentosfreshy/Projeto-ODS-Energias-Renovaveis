package br.com.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;


@Entity
@Table(name = "medicoes")
public class Medicao {
    @Id@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dataMedicao;
    private BigDecimal quantidadeKwh;

    @ManyToOne
    @JoinColumn(name = "instalacao_id")
    private Instalacao instalacao;

    public Medicao() {
    }

    public Medicao(LocalDate dataMedicao, BigDecimal quantidadeKwh, Instalacao instalacao) {
        this.dataMedicao = dataMedicao;
        this.quantidadeKwh = quantidadeKwh;
        this.instalacao = instalacao;
    }

    public Long getId() {
        return id;
    }

    public LocalDate getDataMedicao() {
        return dataMedicao;
    }

    public void setDataMedicao(LocalDate dataMedicao) {
        this.dataMedicao = dataMedicao;
    }

    public BigDecimal getQuantidadeKwh() {
        return quantidadeKwh;
    }

    public void setQuantidadeKwh(BigDecimal quantidadeKwh) {
        this.quantidadeKwh = quantidadeKwh;
    }

    public Instalacao getInstalacao() {
        return instalacao;
    }

    public void setInstalacao(Instalacao instalacao) {
        this.instalacao = instalacao;
    }

    @Override
    public String toString() {
        return "Medicao{" +
                "id=" + id +
                ", dataMedicao=" + dataMedicao +
                ", quantidadeKwh=" + quantidadeKwh +
                ", instalacao=" + instalacao +
                '}';
    }
}
