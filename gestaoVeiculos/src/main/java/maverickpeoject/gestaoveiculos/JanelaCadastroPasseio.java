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

public class JanelaCadastroPasseio extends JFrame {
    private JTextField txtPlaca = new JTextField();
    private JTextField txtMarca = new JTextField();
    private JTextField txtModelo = new JTextField();
    private JTextField txtCor = new JTextField();
    private JTextField txtQtdRodas = new JTextField();
    private JTextField txtVelocMax = new JTextField();
    private JTextField txtQtdPist = new JTextField();
    private JTextField txtPotencia = new JTextField();
    private JTextField txtQtdPassageiros = new JTextField();

    public JanelaCadastroPasseio() {
        setTitle("Cadastro de Passeio");
        setSize(400, 480);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(11, 2, 5, 5));

        add(new JLabel("  Placa:")); add(txtPlaca);
        add(new JLabel("  Marca:")); add(txtMarca);
        add(new JLabel("  Modelo:")); add(txtModelo);
        add(new JLabel("  Cor:")); add(txtCor);
        add(new JLabel("  Qtd. Rodas:")); add(txtQtdRodas);
        add(new JLabel("  Velocidade Max:")); add(txtVelocMax);
        add(new JLabel("  Qtd. Pistões:")); add(txtQtdPist);
        add(new JLabel("  Potência:")); add(txtPotencia);
        add(new JLabel("  Qtd. Passageiros:")); add(txtQtdPassageiros);

        JButton btnCadastrar = new JButton("Cadastrar");
        JButton btnLimpar = new JButton("Limpar");
        JButton btnSair = new JButton("Sair");

        btnCadastrar.addActionListener(e -> cadastrar());
        btnLimpar.addActionListener(e -> limparCampos());
        btnSair.addActionListener(e -> dispose());

        add(btnCadastrar);
        add(btnLimpar);
        add(new JLabel("")); 
        add(btnSair);
    }

    private void cadastrar() {
        try {
            String placaInput = txtPlaca.getText();

            
            for(Passeio p : Teste.bd.getListaPasseio()){
                if(p.getPlaca().equalsIgnoreCase(placaInput)) throw new VeicExistException();
            }
            for(Carga c : Teste.bd.getListaCarga()){
                if(c.getPlaca().equalsIgnoreCase(placaInput)) throw new VeicExistException();
            }

            Passeio p = new Passeio();
            p.setPlaca(placaInput);
            p.setMarca(txtMarca.getText());
            p.setModelo(txtModelo.getText());
            p.setCor(txtCor.getText());
            p.setQtdRodas(Integer.parseInt(txtQtdRodas.getText()));
            p.setQtdPassageiros(Integer.parseInt(txtQtdPassageiros.getText()));
            p.getMotor().setQtdPist(Integer.parseInt(txtQtdPist.getText()));
            p.getMotor().setPotencia(Integer.parseInt(txtPotencia.getText()));

            try {
                p.setVelocMax(Float.parseFloat(txtVelocMax.getText()));
            } catch (VelocException ve) {
                
                p.setVelocMax(100); 
            }

            Teste.bd.getListaPasseio().add(p);
            JOptionPane.showMessageDialog(this, "Veículo de Passeio cadastrado com sucesso!");
            limparCampos();

        } catch (VeicExistException ve) {
           
            dispose();
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "Verifique campos numéricos.", "Erro", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void limparCampos() {
        txtPlaca.setText(""); txtMarca.setText(""); txtModelo.setText("");
        txtCor.setText(""); txtQtdRodas.setText(""); txtVelocMax.setText("");
        txtQtdPist.setText(""); txtPotencia.setText(""); txtQtdPassageiros.setText("");
        txtPlaca.requestFocus();
    }
}
