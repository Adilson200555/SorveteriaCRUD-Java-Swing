package com.sorveteria.view;

import com.sorveteria.controle.LoginControle;
import com.sorveteria.modelo.Usuario;
import com.sorveteria.util.DatabaseConnection;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import java.awt.GridLayout;
import java.awt.Color;
import java.awt.Container;

public class LoginView extends JFrame {
    private JTextField txtLogin;
    private JPasswordField txtSenha;
    private JButton btnLogin;
    private JLabel lblMensagem;
    private LoginControle loginControle;

    public LoginView() {
        super("Login - Sorveteria CRUD");
        loginControle = new LoginControle();
        initComponents();
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 
    }

    private void initComponents() {
        Container container = getContentPane();
        container.setLayout(new GridLayout(4, 2, 10, 10)); // 4 linhas, 2 colunas, com espaçamento

        txtLogin = new JTextField();
        txtSenha = new JPasswordField();
        btnLogin = new JButton("Entrar");
        lblMensagem = new JLabel("");
        lblMensagem.setForeground(Color.RED);
        
        JButton btnCadastrarNovo = new JButton("Cadastrar Novo Usuário");

        container.add(new JLabel("Login:"));
        container.add(txtLogin);

        container.add(new JLabel("Senha:"));
        container.add(txtSenha);

        container.add(btnLogin);
        container.add(lblMensagem);
        
        // Adiciona um placeholder para o layout ficar melhor
        container.add(new JPanel()); 
        container.add(btnCadastrarNovo); 

        // Listener para o botão Login
        btnLogin.addActionListener(e -> {
            String login = txtLogin.getText();
            String senha = new String(txtSenha.getPassword());

            Usuario usuarioLogado = loginControle.autenticar(login, senha);

            if (usuarioLogado != null) {
                lblMensagem.setForeground(Color.BLUE);
                lblMensagem.setText("Bem-vindo!");
                // Abre a tela principal e fecha o login
                dispose(); 
                new MainMenuView(usuarioLogado).setVisible(true);
            } else {
                lblMensagem.setForeground(Color.RED);
                lblMensagem.setText("Login ou senha inválidos.");
            }
        });
        
        // Listener para o botão Cadastro
        btnCadastrarNovo.addActionListener(e -> {
            String novoLogin = JOptionPane.showInputDialog(this, "Novo Login:");
            if (novoLogin == null || novoLogin.trim().isEmpty()) return;
            
            String novaSenha = JOptionPane.showInputDialog(this, "Nova Senha:");
            if (novaSenha == null || novaSenha.trim().isEmpty()) return;
            
            String novoNome = JOptionPane.showInputDialog(this, "Nome Completo:");
            if (novoNome == null || novoNome.trim().isEmpty()) novoNome = novoLogin; 

            Usuario novoUsuario = new Usuario(0, novoLogin, novaSenha, novoNome);
            String resultado = loginControle.cadastrarUsuario(novoUsuario);
            JOptionPane.showMessageDialog(this, resultado);
        });
    }

    // PONTO DE ENTRADA DA APLICAÇÃO
    public static void main(String[] args) {
        // 1. Garante que as tabelas sejam criadas ao iniciar a aplicação
        DatabaseConnection.createTables(); 
        
        // 2. Inicia a interface gráfica na Thread de Eventos (necessário para Swing)
        SwingUtilities.invokeLater(() -> new LoginView().setVisible(true));
    }
}