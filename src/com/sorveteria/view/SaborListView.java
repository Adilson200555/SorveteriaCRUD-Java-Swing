package com.sorveteria.view;

import com.sorveteria.controle.SaborControle;
import com.sorveteria.modelo.Sabor;
import com.sorveteria.modelo.Usuario;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;

public class SaborListView extends JFrame {
    private Usuario usuarioLogado;
    private JTable tableSabores;
    private DefaultTableModel tableModel;
    private SaborControle saborControle;

    public SaborListView(Usuario usuarioLogado) {
        super("Estoque de Sabores");
        this.usuarioLogado = usuarioLogado;
        saborControle = new SaborControle();
        initComponents();
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 
        setLocationRelativeTo(null);
        carregarSabores();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        // 1. Configuração da Tabela
        tableModel = new DefaultTableModel(new Object[]{"ID", "Nome", "Preço/Kg", "Estoque (Kg)", "Cadastrado Por"}, 0) {
            // Torna as células não editáveis
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };
        tableSabores = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tableSabores);
        add(scrollPane, BorderLayout.CENTER);

        // 2. Configuração dos Botões de Ação
        JPanel panelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER));
        
        JButton btnNovoSabor = new JButton("Novo Sabor");
        JButton btnEditarSabor = new JButton("Editar Sabor");
        JButton btnExcluirSabor = new JButton("Excluir Sabor");

        panelBotoes.add(btnNovoSabor);
        panelBotoes.add(btnEditarSabor);
        panelBotoes.add(btnExcluirSabor);
        add(panelBotoes, BorderLayout.SOUTH);

        // 3. Ações dos Botões
        btnNovoSabor.addActionListener(e -> {
            new SaborFormView(null, usuarioLogado, this).setVisible(true);
        });

        btnEditarSabor.addActionListener(e -> {
            int selectedRow = tableSabores.getSelectedRow();
            if (selectedRow >= 0) {
                int idSabor = (int) tableModel.getValueAt(selectedRow, 0);
                Sabor saborParaEditar = saborControle.buscarSaborPorId(idSabor);
                if (saborParaEditar != null) {
                    new SaborFormView(saborParaEditar, usuarioLogado, this).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Sabor não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Selecione um sabor para editar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        });

        btnExcluirSabor.addActionListener(e -> {
            int selectedRow = tableSabores.getSelectedRow();
            if (selectedRow >= 0) {
                int idSabor = (int) tableModel.getValueAt(selectedRow, 0);
                int confirm = JOptionPane.showConfirmDialog(this, 
                                "Tem certeza que deseja excluir o sabor com ID " + idSabor + "?", 
                                "Confirmar Exclusão", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    String mensagem = saborControle.excluirSabor(idSabor);
                    JOptionPane.showMessageDialog(this, mensagem);
                    carregarSabores(); // Atualiza a lista
                }
            } else {
                JOptionPane.showMessageDialog(this, "Selecione um sabor para excluir.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        });
    }

    public void carregarSabores() {
        tableModel.setRowCount(0); // Limpa a tabela
        List<Sabor> sabores = saborControle.listarSabores();
        for (Sabor sabor : sabores) {
            tableModel.addRow(new Object[]{
                sabor.getIdSabor(),
                sabor.getNome(),
                String.format("%.2f", sabor.getPrecoPorKg()),
                String.format("%.3f", sabor.getEstoqueKg()),
                sabor.getUsuarioCadastro() != null ? sabor.getUsuarioCadastro().getNome() : "N/A"
            });
        }
    }
}