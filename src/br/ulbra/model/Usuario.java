/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.ulbra.model;

/**
 *
 * @author morce
 */
public class Usuario {

    private String login;
    private String senha;
    private String nome;
    private boolean ativo;
    private int id;

    public Usuario() {
    }
    
    

    public Usuario(String login, String senha, String nome, boolean ativo, int id) {
        this.login = login;
        this.senha = senha;
        this.nome = nome;
        this.ativo = ativo;
        this.id = id;
    }

   
   

    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

  
    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    

  
}
