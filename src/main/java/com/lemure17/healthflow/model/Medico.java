package com.lemure17.healthflow.model;

public class Medico {

    private Long codigo;
    private String crm;
    private String nome;
    private String especialidade;
    private String contato;

    public Medico() {
    }

    public Medico(Long codigo, String crm, String nome,
                  String especialidade, String contato) {
        this.codigo = codigo;
        this.crm = crm;
        this.nome = nome;
        this.especialidade = especialidade;
        this.contato = contato;
    }

   
    public Long getCodigo() {
        return codigo;
    }

    public void setCodigo(Long codigo) {
        this.codigo = codigo;
    }

    public String getCrm() {
        return crm;
    }

    public void setCrm(String crm) {
        this.crm = crm;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String getContato() {
        return contato;
    }

    public void setContato(String contato) {
        this.contato = contato;
    }

    @Override
    public String toString() {
        return "Medico{" +
                "codigo=" + codigo +
                ", crm='" + crm + '\'' +
                ", nome='" + nome + '\'' +
                ", especialidade='" + especialidade + '\'' +
                ", contato='" + contato + '\'' +
                '}';
    }
}
