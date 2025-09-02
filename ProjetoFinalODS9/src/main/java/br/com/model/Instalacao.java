package br.com.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "instalacoes")
public class Instalacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String descricao;
    private BigDecimal custo;
    private LocalDate datacadastro;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "tipo_energia_id")
    private TipoEnergia tipoEnergia;

    public Instalacao() {
    }

    public Instalacao(String nome, String descricao, BigDecimal custo, LocalDate datacadastro, Cliente cliente, TipoEnergia tipoEnergia) {
        this.nome = nome;
        this.descricao = descricao;
        this.custo = custo;
        this.datacadastro = datacadastro;
        this.cliente = cliente;
        this.tipoEnergia = tipoEnergia;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public BigDecimal getCusto() {
        return custo;
    }

    public LocalDate getDatacadastro() {
        return datacadastro;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public TipoEnergia getTipoEnergia() {
        return tipoEnergia;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setCusto(BigDecimal custo) {
        this.custo = custo;
    }

    public void setDatacadastro(LocalDate datacadastro) {
        this.datacadastro = datacadastro;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setTipoEnergia(TipoEnergia tipoEnergia) {
        this.tipoEnergia = tipoEnergia;
    }

    @Override
    public String toString() {
        return "Instalacao{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", descricao='" + descricao + '\'' +
                ", custo=" + custo +
                ", datacadastro=" + datacadastro +
                ", cliente=" + cliente.getNome() +
                ", tipoEnergia=" + tipoEnergia.getNome() +
                '}';
    }
}
