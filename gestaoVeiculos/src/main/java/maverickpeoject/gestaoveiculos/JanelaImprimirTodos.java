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
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class JanelaImprimirTodos extends JFrame {
    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private String tipo;

    public JanelaImprimirTodos(String tipo) {
        this.tipo = tipo;
        setTitle("Listagem Geral - " + tipo);
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        if (tipo.equals("Passeio")) {
            modeloTabela = new DefaultTableModel(new Object[]{
                    "Placa", "Marca", "Modelo", "Cor", "Veloc Max", "Pistões", "Potência", "Passageiros"
            }, 0);
        } else {
            modeloTabela = new DefaultTableModel(new Object[]{
                    "Placa", "Marca", "Modelo", "Cor", "Veloc Max", "Pistões", "Potência", "Carga Max", "Tara"
            }, 0);
        }

        tabela = new JTable(modeloTabela);
        JScrollPane scroll = new JScrollPane(tabela);

        JButton btnImprimir = new JButton("Imprimir Todos (Atualizar)");
        JButton btnExcluirTodos = new JButton("Excluir Todos");
        JButton btnSair = new JButton("Sair");

        JPanel panelBotoes = new JPanel();
        panelBotoes.add(btnImprimir);
        panelBotoes.add(btnExcluirTodos);
        panelBotoes.add(btnSair);

        add(scroll, BorderLayout.CENTER);
        add(panelBotoes, BorderLayout.SOUTH);

        btnImprimir.addActionListener(e -> carregarDados());

        btnExcluirTodos.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Tem certeza que deseja excluir TODOS?", "Confirmação", JOptionPane.YES_NO_OPTION);
            if(confirm == JOptionPane.YES_OPTION) {
                if (tipo.equals("Passeio")) Teste.bd.getListaPasseio().clear();
                else Teste.bd.getListaCarga().clear();

                modeloTabela.setRowCount(0);
                JOptionPane.showMessageDialog(this, "Todos os dados foram apagados.");
            }
        });

        btnSair.addActionListener(e -> dispose());

        carregarDados();
    }

    private void carregarDados() {
        modeloTabela.setRowCount(0);
        if (tipo.equals("Passeio")) {
            List<Passeio> lista = Teste.bd.getListaPasseio();
            for (Passeio p : lista) {
                modeloTabela.addRow(new Object[]{
                        p.getPlaca(), p.getMarca(), p.getModelo(), p.getCor(),
                        p.getVelocMax(), p.getMotor().getQtdPist(), p.getMotor().getPotencia(),
                        p.getQtdPassageiros()
                });
            }
        } else {
            List<Carga> lista = Teste.bd.getListaCarga();
            for (Carga c : lista) {
                modeloTabela.addRow(new Object[]{
                        c.getPlaca(), c.getMarca(), c.getModelo(), c.getCor(),
                        c.getVelocMax(), c.getMotor().getQtdPist(), c.getMotor().getPotencia(),
                        c.getCargaMax(), c.getTara()
                });
            }
        }
    }
}
