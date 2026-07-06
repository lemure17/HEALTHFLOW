package com.lemure17.healthflow.model;

class Paciente {

    private long id;
    private String cpf;
    private String nome;
    private String endereco;
    private String contato;
    private String planoSaude;

    public Paciente() {}

    public Paciente(long id, String cpf, String nome, String endereco, String contato, String planoSaude) {
        this.id = id;
        this.cpf = cpf;
        this.nome = nome;
        this.endereco = endereco;
        this.contato = contato;
        this.planoSaude = planoSaude;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public String getContato() { return contato; }
    public void setContato(String contato) { this.contato = contato; }

    public String getPlanoSaude() { return planoSaude; }
    public void setPlanoSaude(String planoSaude) { this.planoSaude = planoSaude; }
    
    @Override
    public String toString() {
        return "Paciente{" +
                "cpf='" + cpf + '\'' +
                ", nome='" + nome + '\'' +
                ", endereco='" + endereco + '\'' +
                ", contato='" + contato + '\'' +
                ", planoSaude='" + planoSaude + '\'' +
                '}';
    }

}
