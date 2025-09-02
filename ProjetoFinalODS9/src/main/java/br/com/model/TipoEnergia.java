package br.com.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tipos_energia")
public class TipoEnergia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    public TipoEnergia() {
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "TipoEnergia{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                '}';
    }
}
