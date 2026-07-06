package com.lemure17.healthflow.model;

public class Prontuario {

    private Long codigo;
    private String descricao;
    private String observacao;
    private Long consultaId;

    public Prontuario() {
    }

    public Prontuario(Long codigo,
                      String descricao,
                      String observacao,
                      Long consultaId) {

        this.codigo = codigo;
        this.descricao = descricao;
        this.observacao = observacao;
        this.consultaId = consultaId;
    }

    public Long getCodigo() {
        return codigo;
    }

    public void setCodigo(Long codigo) {
        this.codigo = codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public Long getConsultaId() {
        return consultaId;
    }

    public void setConsultaId(Long consultaId) {
        this.consultaId = consultaId;
    }

    @Override
    public String toString() {
        return "Prontuario{" +
                "codigo=" + codigo +
                ", descricao='" + descricao + '\'' +
                ", observacao='" + observacao + '\'' +
                ", consultaId=" + consultaId +
                '}';
    }
}