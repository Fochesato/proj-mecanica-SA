package com.mecanica.model;

public class Cliente {
    private Integer id_cliente;
    private String nome;
    private String telefone;

    public Cliente() {

    };

    public Cliente(String nome, String telefone) {
        this.nome = nome;
        this.telefone = telefone;
    }

    public Cliente(Integer id_cliente, String nome, String telefone) {
        this.id_cliente = id_cliente;
        this.nome = nome;
        this.telefone = telefone;
    }

    public Integer getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(Integer id_cliente) {
        this.id_cliente = id_cliente;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    @Override
    public String toString() {
        return "ID do cliente: " + id_cliente +
                ", Nome: " + nome +
                ", Telefone: " + telefone;
    }

}
