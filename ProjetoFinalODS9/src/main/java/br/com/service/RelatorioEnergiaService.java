package br.com.service;

import br.com.dao.RelatorioEnergiaDAO;
import br.com.vo.MediaKwhInstalacaoVO;
import br.com.vo.MediaKwhTipoEnergiaVO;
import br.com.vo.QuantidadeInstalacoesVO;
import jakarta.persistence.EntityManager;

import java.util.List;

public class RelatorioEnergiaService {

    private RelatorioEnergiaDAO relatorioDAO;

    public RelatorioEnergiaService(EntityManager em) {
        this.relatorioDAO = new RelatorioEnergiaDAO(em);
    }

    public QuantidadeInstalacoesVO contarTotalDeInstalacoes() {
        return relatorioDAO.contarTotalDeInstalacoes();
    }

    public MediaKwhInstalacaoVO mediaKwhPorInstalacao(Long instalacaoId) {
        return relatorioDAO.mediaKwhPorInstalacao(instalacaoId);
    }

    public List<MediaKwhTipoEnergiaVO> mediaKwhPorTipoDeEnergia() {
        return relatorioDAO.mediaKwhPorTipoDeEnergia();
    }
}
