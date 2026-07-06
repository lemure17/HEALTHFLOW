package com.lemure17.healthflow.model;

import java.time.LocalTime;

public class ItemReceituario {

    private Long codigo;
    private Double dosagem;
    private LocalTime intervaloEntreDoses;
    private String observacao;
    private Long receituarioId;
    private Long medicamentoId;

    public ItemReceituario() {
    }

    public ItemReceituario(Long codigo,
                           Double dosagem,
                           LocalTime intervaloEntreDoses,
                           String observacao,
                           Long receituarioId,
                           Long medicamentoId) {

        this.codigo = codigo;
        this.dosagem = dosagem;
        this.intervaloEntreDoses = intervaloEntreDoses;
        this.observacao = observacao;
        this.receituarioId = receituarioId;
        this.medicamentoId = medicamentoId;
    }

    public Long getCodigo() {
        return codigo;
    }

    public void setCodigo(Long codigo) {
        this.codigo = codigo;
    }

    public Double getDosagem() {
        return dosagem;
    }

    public void setDosagem(Double dosagem) {
        this.dosagem = dosagem;
    }

    public LocalTime getIntervaloEntreDoses() {
        return intervaloEntreDoses;
    }

    public void setIntervaloEntreDoses(LocalTime intervaloEntreDoses) {
        this.intervaloEntreDoses = intervaloEntreDoses;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public Long getReceituarioId() {
        return receituarioId;
    }

    public void setReceituarioId(Long receituarioId) {
        this.receituarioId = receituarioId;
    }

    public Long getMedicamentoId() {
        return medicamentoId;
    }

    public void setMedicamentoId(Long medicamentoId) {
        this.medicamentoId = medicamentoId;
    }

    @Override
    public String toString() {
        return "ItemReceituario{" +
                "codigo=" + codigo +
                ", dosagem=" + dosagem +
                ", intervaloEntreDoses=" + intervaloEntreDoses +
                ", observacao='" + observacao + '\'' +
                ", receituarioId=" + receituarioId +
                ", medicamentoId=" + medicamentoId +
                '}';
    }
}