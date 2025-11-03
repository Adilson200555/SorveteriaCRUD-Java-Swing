package com.sorveteria.view;

import com.sorveteria.modelo.Usuario;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.BorderFactory;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Font;

public class MainMenuView extends JFrame {
    private Usuario usuarioLogado;
    private JLabel lblBemVindo;

    public MainMenuView(Usuario usuarioLogado) {
        super("Menu Principal - Sorveteria CRUD");
        this.usuarioLogado = usuarioLogado;
        initComponents();
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        lblBemVindo = new JLabel("Bem-vindo(a), " + usuarioLogado.getNome() + "!", JLabel.CENTER);
        lblBemVindo.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblBemVindo, BorderLayout.NORTH);

        JPanel panelBotoes = new JPanel(new GridLayout(3, 1, 10, 10));
        panelBotoes.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        // Ponto solicitado no projeto: Adição da opção de acesso ao cadastro
        JButton btnSabores = new JButton("Cadastro/Estoque de Sabores"); 
        btnSabores.addActionListener(e -> {
            // A tela de listagem de sabores será aberta aqui
            new SaborListView(usuarioLogado).setVisible(true);
        });
        panelBotoes.add(btnSabores);
        
        JButton btnLogout = new JButton("Sair / Logout");
        btnLogout.addActionListener(e -> {
            // Volta para a tela de login
            dispose();
            new LoginView().setVisible(true);
        });
        panelBotoes.add(btnLogout);

        add(panelBotoes, BorderLayout.CENTER);
    }
}