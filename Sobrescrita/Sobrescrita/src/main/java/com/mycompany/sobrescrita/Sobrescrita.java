package com.mycompany.sobrescrita;


import com.mycompany.sobrescrita.Pessoa;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */



/**
 *
 * @author 2830482511010
 */
public class Sobrescrita {

    public static void main(String[] args) {
        Pessoa p = new Pessoa("Laysla", 12345678, 900);
        p.exibirDados();
        Aluno a = new Aluno("Marcia", 154782, 2145236, 14763);
        a.exibirDados();
        a.exibirDados("teste");
        //p.alterarDadosPessoa();
        //p.exibirDados();
        a.alterarNomeAluno();
        a.exibirDados();
        
        
    }
}
