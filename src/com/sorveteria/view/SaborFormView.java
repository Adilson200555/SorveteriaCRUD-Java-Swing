package com.sorveteria.view;

import com.sorveteria.controle.SaborControle;
import com.sorveteria.modelo.Sabor;
import com.sorveteria.modelo.Usuario;

import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.BorderFactory;

import java.awt.GridLayout;

public class SaborFormView extends JDialog {
    private Sabor saborAtual; 
    private Usuario usuarioLogado;
    private SaborListView parentView; 
    
    private JTextField txtNome, txtDescricao, txtPreco, txtEstoque;
    private JButton btnSalvar, btnCancelar;
    private SaborControle saborControle;

    public SaborFormView(Sabor saborParaEditar, Usuario usuarioLogado, SaborListView parentView) {
        // Define o JDialog como modal, bloqueando a janela pai até ser fechado
        super(parentView, saborParaEditar == null ? "Cadastrar Novo Sabor" : "Editar Sabor", true);
        
        this.saborAtual = saborParaEditar;
        this.usuarioLogado = usuarioLogado;
        this.parentView = parentView;
        saborControle = new SaborControle();
        
        initComponents();
        preencherFormulario();
        
        setSize(400, 300);
        setLocationRelativeTo(parentView);
    }

    private void initComponents() {
        // Painel para organizar os componentes
        JPanel contentPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Inicialização dos campos
        txtNome = new JTextField();
        txtDescricao = new JTextField();
        txtPreco = new JTextField();
        txtEstoque = new JTextField();
        
        btnSalvar = new JButton("Salvar");
        btnCancelar = new JButton("Cancelar");

        // Adicionando ao painel
        contentPanel.add(new JLabel("Nome:"));
        contentPanel.add(txtNome);

        contentPanel.add(new JLabel("Descrição:"));
        contentPanel.add(txtDescricao);

        contentPanel.add(new JLabel("Preço por Kg (Ex: 15.50):"));
        contentPanel.add(txtPreco);

        contentPanel.add(new JLabel("Estoque (Kg - Ex: 50.000):"));
        contentPanel.add(txtEstoque);

        contentPanel.add(btnSalvar);
        contentPanel.add(btnCancelar);
        
        add(contentPanel);

        btnSalvar.addActionListener(e -> salvarSabor());
        btnCancelar.addActionListener(e -> dispose());
    }

    private void preencherFormulario() {
        if (saborAtual != null) {
            txtNome.setText(saborAtual.getNome());
            txtDescricao.setText(saborAtual.getDescricao());
            // Formata os números para exibição
            txtPreco.setText(String.format("%.2f", saborAtual.getPrecoPorKg()).replace(",", "."));
            txtEstoque.setText(String.format("%.3f", saborAtual.getEstoqueKg()).replace(",", "."));
        }
    }

    private void salvarSabor() {
        try {
            String nome = txtNome.getText();
            String descricao = txtDescricao.getText();
            
            // Usar Double.parseDouble para converter o texto (espera ponto como separador decimal)
            double preco = Double.parseDouble(txtPreco.getText().replace(",", "."));
            double estoque = Double.parseDouble(txtEstoque.getText().replace(",", "."));

            if (saborAtual == null) { 
                saborAtual = new Sabor();
            }
            saborAtual.setNome(nome);
            saborAtual.setDescricao(descricao);
            saborAtual.setPrecoPorKg(preco);
            saborAtual.setEstoqueKg(estoque);
            saborAtual.setUsuarioCadastro(usuarioLogado); 

            // Chama a lógica de negócio (Controle)
            String mensagem = saborControle.salvar(saborAtual);
            JOptionPane.showMessageDialog(this, mensagem);

            if (mensagem.contains("sucesso")) { 
                parentView.carregarSabores(); 
                dispose(); 
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Preço e Estoque devem ser números válidos (use ponto para decimal).", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar sabor: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}