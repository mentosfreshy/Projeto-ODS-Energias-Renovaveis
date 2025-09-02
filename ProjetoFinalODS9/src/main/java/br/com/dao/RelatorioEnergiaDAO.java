package br.com.dao;

import br.com.vo.MediaKwhInstalacaoVO;
import br.com.vo.MediaKwhTipoEnergiaVO;
import br.com.vo.QuantidadeInstalacoesVO;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.stream.Collectors;

public class RelatorioEnergiaDAO {

    private EntityManager em;

    public RelatorioEnergiaDAO(EntityManager em) {
        this.em = em;
    }

    public QuantidadeInstalacoesVO contarTotalDeInstalacoes() {
        String jpql = "SELECT COUNT(i) FROM Instalacao i";
        Long total = em.createQuery(jpql, Long.class).getSingleResult();
        return new QuantidadeInstalacoesVO(total);
    }

    public MediaKwhInstalacaoVO mediaKwhPorInstalacao(Long instalacaoId) {
        String jpql = "SELECT AVG(m.quantidadeKwh) FROM Medicao m WHERE m.instalacao.id = :id";
        Double media = em.createQuery(jpql, Double.class)
                .setParameter("id", instalacaoId)
                .getSingleResult();
        return new MediaKwhInstalacaoVO(instalacaoId, media);
    }

    public List<MediaKwhTipoEnergiaVO> mediaKwhPorTipoDeEnergia() {
        String jpql = "SELECT te.nome, AVG(m.quantidadeKwh) " +
                "FROM Medicao m " +
                "JOIN m.instalacao i " +
                "JOIN i.tipoEnergia te " +
                "GROUP BY te.nome";

        List<Object[]> resultados = em.createQuery(jpql, Object[].class).getResultList();

        return resultados.stream()
                .map(obj -> new MediaKwhTipoEnergiaVO((String) obj[0], (Double) obj[1]))
                .collect(Collectors.toList());
    }
}
