package com.mycompany.sobrescrita;

import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *Classe herdeira de Pessoa para implementar a sobrescrita
 * @author 2830482511010 - Laysla
 * Data: 16/11/2026
 */
public class Aluno extends Pessoa {
    int ra;
    //float nota;

    public Aluno(String nome, int CPF, int codigo, int ra) {
        super(nome, CPF, codigo);
        this.ra = ra;
        //this.nota = nota;
    }
    
   
   /* public void alterarDadosAluno(){
        String nome;
        int cpf;
        int codigo;
        int ra;
        
        nome = JOptionPane.showInputDialog("Novo nome: ");
        cpf = Integer.parseInt(JOptionPane.showInputDialog("Novo cpf: "));
        codigo = Integer.parseInt(JOptionPane.showInputDialog("Novo codigo: "));
        ra = Integer.parseInt(JOptionPane.showInputDialog("Novo ra: "));
         
    }
*/
    
    public void alterarNomeAluno(){
        int ra;
        ra = Integer.parseInt(JOptionPane.showInputDialog("Digite seu RA: "));
        
        if(getra() == ra){
            String novoNome;
            novoNome = JOptionPane.showInputDialog("Novo Nome: ");
            setNome(novoNome);
            JOptionPane.showMessageDialog(null,"Nome alterado com sucesso!!!!!!!!!!");     
        }else{
            JOptionPane.showMessageDialog(null,"Não foi possivel!!!!!!!!!!"); 
        }
    }
    
    @Override
    public void exibirDados(){
        System.out.println("Dados de aluno ");
        System.out.println("Nome: " + getNome());
        System.out.println("RA: " + getra());
        
    }
    public void exibirDados(String w){
        System.out.println("Dados de aluno(sobrecarregado)");
        System.out.println("Nome: " + getNome() + " cpf: "+ getCPF() + " RA: " + getra());
    }
    
    public void setra(int ra){
        this.ra = ra;
    }
    public int getra(){
        return ra;
    }
    
}
