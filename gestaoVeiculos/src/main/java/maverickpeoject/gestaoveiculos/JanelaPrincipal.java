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

public class JanelaPrincipal extends JFrame {
    public JanelaPrincipal() {
        setTitle("Gestão de Veículos");
        setSize(500, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(1, 3, 10, 10));

        JButton btnPasseio = new JButton("Menu Passeio");
        JButton btnCarga = new JButton("Menu Carga");
        JButton btnSairGeral = new JButton("Sair do Sistema");

        btnPasseio.addActionListener(e -> new JanelaMenuTipo("Passeio").setVisible(true));
        btnCarga.addActionListener(e -> new JanelaMenuTipo("Carga").setVisible(true));
        btnSairGeral.addActionListener(e -> System.exit(0));

        add(btnPasseio);
        add(btnCarga);
        add(btnSairGeral);
    }
}