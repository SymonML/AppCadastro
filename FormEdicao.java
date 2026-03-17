/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Syminho
 */
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FormEdicao extends JFrame {

    public FormEdicao(int id, String nome, String email,
                      String telefone, DefaultTableModel modelo, int linha) {
        setTitle("Editar Usuário");
        setSize(350, 280);
        setLocationRelativeTo(null);

        JTextField txtNome     = new JTextField(nome);
        JTextField txtEmail    = new JTextField(email);
        JTextField txtTelefone = new JTextField(telefone);
        JPasswordField txtSenha = new JPasswordField();

        JPanel painel = new JPanel(new GridLayout(5, 2, 8, 8));
        painel.setBorder(BorderFactory.createEmptyBorder(16, 16, 8, 16));
        painel.add(new JLabel("Nome:"));      painel.add(txtNome);
        painel.add(new JLabel("Email:"));     painel.add(txtEmail);
        painel.add(new JLabel("Telefone:"));  painel.add(txtTelefone);
        painel.add(new JLabel("Nova senha:")); painel.add(txtSenha);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.addActionListener(e -> {
            String novaSenha = new String(txtSenha.getPassword());

            if (novaSenha.isBlank()) {
                JOptionPane.showMessageDialog(this,
                    "Informe a senha para confirmar a edição.",
                    "Atenção", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Usuario atualizado = new Usuario(
                id,
                txtNome.getText(),
                txtEmail.getText(),
                txtTelefone.getText(),
                novaSenha
            );

            MySQLRepository.getInstance().atualizar(atualizado);

            modelo.setValueAt(txtNome.getText(),     linha, 1);
            modelo.setValueAt(txtEmail.getText(),    linha, 2);
            modelo.setValueAt(txtTelefone.getText(), linha, 3);

            JOptionPane.showMessageDialog(this, "Usuário atualizado com sucesso!");
            dispose();
        });

        JPanel painelBotao = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        painelBotao.add(btnSalvar);

        add(painel, BorderLayout.CENTER);
        add(painelBotao, BorderLayout.SOUTH);
    }
}
