package br.com.vo;

public class QuantidadeInstalacoesVO {

    private Long total;

    public QuantidadeInstalacoesVO(Long total) {
        this.total = total;
    }

    public Long getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return "Quantidade total de instalações: " + getTotal();
    }

}
