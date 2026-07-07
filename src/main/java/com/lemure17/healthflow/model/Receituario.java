package com.lemure17.healthflow.model;

public class Receituario {
    
    private Long codigo;
    private String observacao;
    private Long prontuarioId;

    public Receituario() {
    }

    public Receituario(Long codigo, String observacao, Long prontuarioId) {
        this.codigo = codigo;
        this.observacao = observacao;
        this.prontuarioId = prontuarioId;
    }

    public Long getCodigo() {
        return codigo;
    }

    public void setCodigo(Long codigo) {
        this.codigo = codigo;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public Long getProntuarioId() {
        return prontuarioId;
    }

    public void setProntuarioId(Long prontuarioId) {
        this.prontuarioId = prontuarioId;
    }

    @Override
    public String toString() {
        return "Receituario{" +
                "codigo=" + codigo +
                ", observacao='" + observacao + '\'' +
                ", prontuarioId=" + prontuarioId +
                '}';
    }
    
}
