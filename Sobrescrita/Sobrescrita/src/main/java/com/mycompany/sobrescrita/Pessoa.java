package com.mycompany.sobrescrita;

import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * Classe criada parea demonstrar a sobrescrita de métodos
 * @author 2830482511010 - Laysla Guedes
 * Criado: 16/11/2026
 */
public class Pessoa {
   private String nome;
   private int CPF;
   private int codigo;

    public Pessoa(String nome, int CPF, int codigo) {
        this.nome = nome;
        this.CPF = CPF;
        this.codigo = codigo;
    }
    public void exibirDados(){
        System.out.println("Dados de Pessoa: ");
        System.out.println("Nome: "+ getNome()); 
    }
    
    //Métodos para alterar os dados de uma Pessoa
    public void alterarDadosPessoa(){
        String nome;
        int cpf;
        int codigo;
        
        nome = JOptionPane.showInputDialog("Novo nome: ");
        cpf = Integer.parseInt(JOptionPane.showInputDialog("Novo cpf: "));
        codigo = Integer.parseInt(JOptionPane.showInputDialog("Novo codigo: "));
    }
            
            
            
    //métodos assessores - ste e get
    protected void setNome(String nome){
        this.nome = nome;
    }
    protected String getNome(){
        return nome;
    }
    
    protected void setCPF(int CPF){
        this.CPF = CPF;
    }
    protected int getCPF(){
        return CPF;
    }
    protected void setcodigo(int codigo){
        this.codigo = codigo;
    }
    protected int getcodigo(){
        return codigo;
    }
    
}
