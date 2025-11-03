package com.sorveteria.controle;

import com.sorveteria.dao.UsuarioDAO;
import com.sorveteria.modelo.Usuario;
import com.sorveteria.util.HashUtil;

public class LoginControle {
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    public Usuario autenticar(String login, String senha) {
        if (login == null || login.trim().isEmpty() || senha == null || senha.trim().isEmpty()) {
            return null; // Login e senha são obrigatórios
        }
        
        String senhaHash = HashUtil.gerarHashSha256(senha); 
        
        return usuarioDAO.buscarPorLoginESenha(login, senhaHash);
    }
    
    public String cadastrarUsuario(Usuario usuario) {
        if (usuario.getLogin() == null || usuario.getLogin().trim().isEmpty() || 
            usuario.getSenha() == null || usuario.getSenha().trim().isEmpty()) {
            return "Login e senha são obrigatórios para o cadastro.";
        }
        
        String senhaOriginal = usuario.getSenha();
        
        usuario.setSenha(HashUtil.gerarHashSha256(senhaOriginal));
        usuarioDAO.cadastrar(usuario);
        
        return "Usuário " + usuario.getLogin() + " cadastrado com sucesso!";
    }
}