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
import java.util.List;

public class FormListagem extends JFrame {

    public FormListagem() {
        setTitle("Listagem de Usuários");
        setSize(500, 350);
        setLocationRelativeTo(null);

        String[] colunas = {"ID", "Nome", "Email", "Telefone"};
        DefaultTableModel modelo = new DefaultTableModel(colunas, 0);

        JTable tabela = new JTable(modelo);
        tabela.setDefaultEditor(Object.class, null);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        List<Usuario> usuarios = MySQLRepository.getInstance().listarUsuarios();
        for (Usuario u : usuarios) {
            modelo.addRow(new Object[]{
                u.getId(), u.getNome(), u.getEmail(), u.getTelefone()
            });
        }

        JButton btnNovo   = new JButton("Novo Usuário");
        JButton btnEditar = new JButton("Editar");
        JButton btnApagar = new JButton("Apagar");

        btnNovo.addActionListener(e -> new FormCadastro().setVisible(true));

        btnApagar.addActionListener(e -> {
            int linhaSelecionada = tabela.getSelectedRow();
            if (linhaSelecionada == -1) {
                JOptionPane.showMessageDialog(this,
                    "Selecione um usuário na tabela primeiro.",
                    "Atenção", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int confirmar = JOptionPane.showConfirmDialog(this,
                "Tem certeza que deseja apagar este usuário?",
                "Confirmar exclusão", JOptionPane.YES_NO_OPTION);
            if (confirmar == JOptionPane.YES_OPTION) {
                int id = (int) tabela.getValueAt(linhaSelecionada, 0);
                MySQLRepository.getInstance().deletarUsuario(id);
                modelo.removeRow(linhaSelecionada);
                JOptionPane.showMessageDialog(this, "Usuário apagado com sucesso!");
            }
        });

        btnEditar.addActionListener(e -> {
            int linhaSelecionada = tabela.getSelectedRow();
            if (linhaSelecionada == -1) {
                JOptionPane.showMessageDialog(this,
                    "Selecione um usuário na tabela primeiro.",
                    "Atenção", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int id          = (int)    tabela.getValueAt(linhaSelecionada, 0);
            String nome     = (String) tabela.getValueAt(linhaSelecionada, 1);
            String email    = (String) tabela.getValueAt(linhaSelecionada, 2);
            String telefone = (String) tabela.getValueAt(linhaSelecionada, 3);
            new FormEdicao(id, nome, email, telefone, modelo, linhaSelecionada).setVisible(true);
        });

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        painelBotoes.add(btnNovo);
        painelBotoes.add(btnEditar);
        painelBotoes.add(btnApagar);

        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);
    }
}