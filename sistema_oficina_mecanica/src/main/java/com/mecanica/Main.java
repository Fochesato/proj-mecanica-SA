package com.mecanica;

import java.util.Scanner;

import com.mecanica.model.Cliente;

import com.mecanica.view.ClienteView;

public class Main {
    public static void main(String[] args) {
        ClienteView clienteView = new ClienteView();
        clienteView.exibirMenu();
    }
}