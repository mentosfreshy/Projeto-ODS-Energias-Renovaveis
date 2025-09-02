package br.com.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "leituras_instalacao")
public class LeituraInstalacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dataLeitura;
    private String observacoes;

    @ManyToOne
    @JoinColumn(name = "instalacao_id")
    private Instalacao instalacao;

    public LeituraInstalacao(){

    }

    public LeituraInstalacao(LocalDate dataLeitura, String observacoes, Instalacao instalacao) {
        this.dataLeitura = dataLeitura;
        this.observacoes = observacoes;
        this.instalacao = instalacao;
    }

    public Long getId() {
        return id;
    }

    public LocalDate getDataLeitura() {
        return dataLeitura;
    }

    public void setDataLeitura(LocalDate dataLeitura) {
        this.dataLeitura = dataLeitura;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public Instalacao getInstalacao() {
        return instalacao;
    }

    public void setInstalacao(Instalacao instalacao) {
        this.instalacao = instalacao;
    }

    @Override
    public String toString() {
        return "LeituraInstalacao{" +
                "id=" + id +
                ", dataLeitura=" + dataLeitura +
                ", observacoes='" + observacoes + '\'' +
                ", instalacao=" + instalacao +
                '}';
    }
}
