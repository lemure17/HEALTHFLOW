package com.lemure17.healthflow.model;

public class Medicamento {

    private Long codigo;
    private String nome;
    private Double dosagem;
    private String tipoDosagem;
    private String descricao;
    private String observacao;

    public Medicamento() {
    }

    public Medicamento(Long codigo,
                        String nome,
                        Double dosagem,
                        String tipoDosagem,
                        String descricao,
                        String observacao) {

        this.codigo = codigo;
        this.nome = nome;
        this.dosagem = dosagem;
        this.tipoDosagem = tipoDosagem;
        this.descricao = descricao;
        this.observacao = observacao;
    }

    public Long getCodigo() {
        return codigo;
    }

    public void setCodigo(Long codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getDosagem() {
        return dosagem;
    }

    public void setDosagem(Double dosagem) {
        this.dosagem = dosagem;
    }

    public String getTipoDosagem() {
        return tipoDosagem;
    }

    public void setTipoDosagem(String tipoDosagem) {
        this.tipoDosagem = tipoDosagem;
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

    @Override
    public String toString() {
        return "Medicamento{" +
                "codigo=" + codigo +
                ", nome='" + nome + '\'' +
                ", dosagem=" + dosagem +
                ", tipoDosagem='" + tipoDosagem + '\'' +
                ", descricao='" + descricao + '\'' +
                ", observacao='" + observacao + '\'' +
                '}';
    }
}