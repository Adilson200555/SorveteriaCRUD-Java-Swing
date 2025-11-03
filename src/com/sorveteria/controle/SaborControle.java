package com.sorveteria.controle;

import com.sorveteria.dao.SaborDAO;
import com.sorveteria.modelo.Sabor;
import java.util.List;

public class SaborControle {
    private SaborDAO saborDAO = new SaborDAO();

    public String salvar(Sabor sabor) {
        if (sabor.getNome() == null || sabor.getNome().trim().isEmpty()) {
            return "O nome do sabor é obrigatório.";
        }
        if (sabor.getPrecoPorKg() <= 0) {
            return "O preço por kg deve ser maior que zero.";
        }
        if (sabor.getEstoqueKg() < 0) {
            return "O estoque não pode ser negativo. Verifique a quantidade.";
        }
        if (sabor.getUsuarioCadastro() == null || sabor.getUsuarioCadastro().getIdUsuario() == 0) {
            return "Erro de sistema: Usuário logado não identificado para o cadastro.";
        }
        
        if (sabor.getIdSabor() == 0) { 
            saborDAO.cadastrar(sabor);
            return "Sabor cadastrado com sucesso!";
        } else {
            saborDAO.atualizar(sabor);
            return "Sabor atualizado com sucesso!";
        }
    }

    public List<Sabor> listarSabores() {
        return saborDAO.listarTodos();
    }
    
    public Sabor buscarSaborPorId(int idSabor) {
        if (idSabor <= 0) {
            return null; 
        }
        return saborDAO.buscarPorId(idSabor);
    }
    
    public String excluirSabor(int idSabor) {
        if (idSabor <= 0) {
            return "ID de sabor inválido para exclusão.";
        }
        
       saborDAO.excluir(idSabor);
        return "Sabor excluído com sucesso!";
    }
}