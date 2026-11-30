package com.mecanica;

import java.util.Scanner;

import com.mecanica.model.Cliente;
import com.mecanica.model.Veiculo;
import com.mecanica.view.ClienteView;
import com.mecanica.view.VeiculoView;

public class Main {
    public static void main(String[] args) {
        VeiculoView veiculoView = new VeiculoView();
        veiculoView.exibirMenu();
    }
}