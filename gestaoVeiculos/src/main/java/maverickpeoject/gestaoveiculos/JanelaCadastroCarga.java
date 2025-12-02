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

public class JanelaCadastroCarga extends JFrame {
    private JTextField txtPlaca = new JTextField();
    private JTextField txtMarca = new JTextField();
    private JTextField txtModelo = new JTextField();
    private JTextField txtCor = new JTextField();
    private JTextField txtQtdRodas = new JTextField();
    private JTextField txtVelocMax = new JTextField();
    private JTextField txtQtdPist = new JTextField();
    private JTextField txtPotencia = new JTextField();
    private JTextField txtCargaMax = new JTextField();
    private JTextField txtTara = new JTextField();

    public JanelaCadastroCarga() {
        setTitle("Cadastro de Carga");
        setSize(400, 520);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(12, 2, 5, 5));

        add(new JLabel("  Placa:")); add(txtPlaca);
        add(new JLabel("  Marca:")); add(txtMarca);
        add(new JLabel("  Modelo:")); add(txtModelo);
        add(new JLabel("  Cor:")); add(txtCor);
        add(new JLabel("  Qtd. Rodas:")); add(txtQtdRodas);
        add(new JLabel("  Velocidade Max:")); add(txtVelocMax);
        add(new JLabel("  Qtd. Pistões:")); add(txtQtdPist);
        add(new JLabel("  Potência:")); add(txtPotencia);
        add(new JLabel("  Carga Máx:")); add(txtCargaMax);
        add(new JLabel("  Tara:")); add(txtTara);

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

            Carga c = new Carga();
            c.setPlaca(placaInput);
            c.setMarca(txtMarca.getText());
            c.setModelo(txtModelo.getText());
            c.setCor(txtCor.getText());
            c.setQtdRodas(Integer.parseInt(txtQtdRodas.getText()));
            c.setCargaMax(Integer.parseInt(txtCargaMax.getText()));
            c.setTara(Integer.parseInt(txtTara.getText()));
            c.getMotor().setQtdPist(Integer.parseInt(txtQtdPist.getText()));
            c.getMotor().setPotencia(Integer.parseInt(txtPotencia.getText()));

            try {
                c.setVelocMax(Float.parseFloat(txtVelocMax.getText()));
            } catch (VelocException ve) {
                
                c.setVelocMax(90);
            }

            Teste.bd.getListaCarga().add(c);
            JOptionPane.showMessageDialog(this, "Veículo de Carga cadastrado com sucesso!");
            limparCampos();

        } catch (VeicExistException ve) {
            
            dispose();
        } catch (NumberFormatException | VelocException nfe) {
            JOptionPane.showMessageDialog(this, "Verifique os campos numéricos.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limparCampos() {
        txtPlaca.setText(""); txtMarca.setText(""); txtModelo.setText("");
        txtCor.setText(""); txtQtdRodas.setText(""); txtVelocMax.setText("");
        txtQtdPist.setText(""); txtPotencia.setText(""); txtCargaMax.setText(""); txtTara.setText("");
        txtPlaca.requestFocus();
    }
}
