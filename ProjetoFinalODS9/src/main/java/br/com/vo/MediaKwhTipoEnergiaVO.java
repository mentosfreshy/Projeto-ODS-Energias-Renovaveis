package br.com.vo;

public class MediaKwhTipoEnergiaVO {

    private String tipoEnergia;
    private Double media;

    public MediaKwhTipoEnergiaVO(String tipoEnergia, Double media) {
        this.tipoEnergia = tipoEnergia;
        this.media = media;
    }

    public String getTipoEnergia() {
        return tipoEnergia;
    }

    public Double getMedia() {
        return media;
    }

    @Override
    public String toString() {
        return "Tipo de Energia: " + tipoEnergia + ", Média de kWh: " + String.format("%.2f", media);
    }

}
