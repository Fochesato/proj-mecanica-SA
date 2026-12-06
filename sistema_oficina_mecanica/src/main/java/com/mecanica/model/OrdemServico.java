package com.mecanica.model;

import java.time.LocalDateTime;

public class OrdemServico {

    private int id_os;
    private int id_veiculo;
    private int id_servico;
    private LocalDateTime data_abertura;
    private double valor_total;
    private String status;

    public OrdemServico() {
    }

    public OrdemServico(int id_os, int id_veiculo, int id_servico,
            LocalDateTime data_abertura, double valor_total, String status) {

        this.id_os = id_os;
        this.id_veiculo = id_veiculo;
        this.id_servico = id_servico;
        this.data_abertura = data_abertura;
        this.valor_total = valor_total;
        this.status = status;
    }

  
    public OrdemServico(int id_veiculo, int id_servico,
            LocalDateTime data_abertura, double valor_total, String status) {

        this.id_veiculo = id_veiculo;
        this.id_servico = id_servico;
        this.data_abertura = data_abertura;
        this.valor_total = valor_total;
        this.status = status;
    }

    public int getId_os() {
        return id_os;
    }

    public void setId_os(int id_os) {
        this.id_os = id_os;
    }

    public int getId_veiculo() {
        return id_veiculo;
    }

    public void setId_veiculo(int id_veiculo) {
        this.id_veiculo = id_veiculo;
    }

    public int getId_servico() {
        return id_servico;
    }

    public void setId_servico(int id_servico) {
        this.id_servico = id_servico;
    }

    public LocalDateTime getData_abertura() {
        return data_abertura;
    }

    public void setData_abertura(LocalDateTime data_abertura) {
        this.data_abertura = data_abertura;
    }

    public double getValor_total() {
        return valor_total;
    }

    public void setValor_total(double valor_total) {
        this.valor_total = valor_total;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "ID da OS: " + id_os +
                ", ID do veículo: " + id_veiculo +
                ", ID do serviço: " + id_servico +
                ", Data de abertura: " + data_abertura +
                ", Valor total: R$ " + String.format("%.2f", valor_total) +
                ", Status: " + status;
    }
}