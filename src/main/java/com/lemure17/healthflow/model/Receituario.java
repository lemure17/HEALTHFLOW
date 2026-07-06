package com.lemure17.healthflow.model;

public class Receituario {
    
    private long codigo;
    private String observacao;
    private Long prontuarioId;

    public Receituario() {
    }

    public Receituario(long codigo, String observacao, Long prontuarioId) {
        this.codigo = codigo;
        this.observacao = observacao;
        this.prontuarioId = prontuarioId;
    }

    public long getCodigo() {
        return codigo;
    }

    public void setCodigo(long codigo) {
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
