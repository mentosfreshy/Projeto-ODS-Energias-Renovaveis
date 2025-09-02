package br.com.vo;

public class MediaKwhInstalacaoVO {

    private Long instalacaoId;
    private Double media;

    public MediaKwhInstalacaoVO(Long instalacaoId, Double media) {
        this.instalacaoId = instalacaoId;
        this.media = media;
    }

    public Long getInstalacaoId() {
        return instalacaoId;
    }

    public Double getMedia() {
        return media;
    }

    @Override
    public String toString() {
        return "Instalação ID: " + instalacaoId + ", Média de kWh: " + String.format("%.2f", media);
    }

}
