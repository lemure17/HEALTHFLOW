package com.lemure17.healthflow.model;

import java.time.LocalDateTime;

public class Consulta {

    private Long codigo;
    private LocalDateTime dataHora;
    private LocalDateTime dataHoraVolta;
    private String observacao;
    private Long medicoId;
    private Long pacienteId;

    public Consulta() {
    }

    public Consulta(Long codigo,
                     LocalDateTime dataHora,
                     LocalDateTime dataHoraVolta,
                     String observacao,
                     Long medicoId,
                     Long pacienteId) {

        this.codigo = codigo;
        this.dataHora = dataHora;
        this.dataHoraVolta = dataHoraVolta;
        this.observacao = observacao;
        this.medicoId = medicoId;
        this.pacienteId = pacienteId;
    }

    public Long getCodigo() {
        return codigo;
    }

    public void setCodigo(Long codigo) {
        this.codigo = codigo;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public LocalDateTime getDataHoraVolta() {
        return dataHoraVolta;
    }

    public void setDataHoraVolta(LocalDateTime dataHoraVolta) {
        this.dataHoraVolta = dataHoraVolta;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public Long getMedicoId() {
        return medicoId;
    }

    public void setMedicoId(Long medicoId) {
        this.medicoId = medicoId;
    }

    public Long getPacienteId() {
        return pacienteId;
    }

    public void setPacienteId(Long pacienteId) {
        this.pacienteId = pacienteId;
    }

    @Override
    public String toString() {
        return "Consulta{" +
                "codigo=" + codigo +
                ", dataHora=" + dataHora +
                ", dataHoraVolta=" + dataHoraVolta +
                ", observacao='" + observacao + '\'' +
                ", medicoId=" + medicoId +
                ", pacienteId=" + pacienteId +
                '}';
    }
}