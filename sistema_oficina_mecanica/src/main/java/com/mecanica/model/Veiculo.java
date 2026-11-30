package com.mecanica.model;

public class Veiculo {
    private Integer id_veiculo;
    private Integer id_cliente;
    private String placa;
    private String modelo;
    private int ano;

    public Veiculo(){
    };

    public Veiculo(String placa, String modelo, int ano, Integer id_cliente) {
        this.placa = placa;
        this.modelo = modelo;
        this.ano = ano;
        this.id_cliente = id_cliente;
    }

    public Veiculo(Integer id_veiculo, String placa, String modelo, int ano, Integer id_cliente) {
        this.id_veiculo = id_veiculo;
        this.placa = placa;
        this.modelo = modelo;
        this.ano = ano;
        this.id_cliente = id_cliente;
    }

    public Integer getId_veiculo() {
        return id_veiculo;
    }

    public void setId_veiculo(Integer id_veiculo) {
        this.id_veiculo = id_veiculo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public Integer getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(Integer id_cliente) {
        this.id_cliente = id_cliente;
    }

    @Override 
    public String toString() {
        return "ID do veículo: " + id_veiculo +
                ", ID do cliente: " + id_cliente +
                ", Placa: " + placa +
                ", Modelo: " + modelo +
                ", Ano: " + ano;
    }
}