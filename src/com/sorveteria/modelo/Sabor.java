package com.sorveteria.modelo;

public class Sabor {
    private int idSabor;
    private String nome;
    private String descricao;
    private double precoPorKg; 
    private double estoqueKg;
    private Usuario usuarioCadastro; 
    public Sabor() {}

    public Sabor(int idSabor, String nome, String descricao, double precoPorKg, double estoqueKg, Usuario usuarioCadastro) {
        this.idSabor = idSabor;
        this.nome = nome;
        this.descricao = descricao;
        this.precoPorKg = precoPorKg;
        this.estoqueKg = estoqueKg;
        this.usuarioCadastro = usuarioCadastro;
    }

    public int getIdSabor() {
        return idSabor;
    }

    public void setIdSabor(int idSabor) {
        this.idSabor = idSabor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getPrecoPorKg() {
        return precoPorKg;
    }

    public void setPrecoPorKg(double precoPorKg) {
        this.precoPorKg = precoPorKg;
    }

    public double getEstoqueKg() {
        return estoqueKg;
    }

    public void setEstoqueKg(double estoqueKg) {
        this.estoqueKg = estoqueKg;
    }

    public Usuario getUsuarioCadastro() {
        return usuarioCadastro;
    }

    public void setUsuarioCadastro(Usuario usuarioCadastro) {
        this.usuarioCadastro = usuarioCadastro;
    }
}