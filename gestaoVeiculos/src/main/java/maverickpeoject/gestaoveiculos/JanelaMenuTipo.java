/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maverickpeoject.gestaoveiculos;

/**
 *
 * @author brunofranca
 */
import javax.swing.*;
import java.awt.*;

public class JanelaMenuTipo extends JFrame {
    private String tipoVeiculo;

    public JanelaMenuTipo(String tipo) {
        this.tipoVeiculo = tipo;
        setTitle("Veículos de " + tipo);
        setSize(350, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 1, 5, 5));

        JButton btnCadastrar = new JButton("Cadastrar");
        JButton btnConsultar = new JButton("Consultar / Excluir pela placa");
        JButton btnImprimir = new JButton("Imprimir / Excluir todos");
        JButton btnSair = new JButton("Sair");

        btnCadastrar.addActionListener(e -> {
            if(tipo.equals("Passeio")) new JanelaCadastroPasseio().setVisible(true);
            else new JanelaCadastroCarga().setVisible(true);
        });

        btnConsultar.addActionListener(e -> new JanelaConsultar(tipo).setVisible(true));

        btnImprimir.addActionListener(e -> new JanelaImprimirTodos(tipo).setVisible(true));

        btnSair.addActionListener(e -> dispose());

        add(btnCadastrar);
        add(btnConsultar);
        add(btnImprimir);
        add(btnSair);
    }
}
