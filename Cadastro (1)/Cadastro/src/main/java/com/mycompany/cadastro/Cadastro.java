/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cadastro;

/**
 *Descroção: classe para gerar objetos de tipo pessoa
 * @author 2830482511010 - Laysla Guedes
 * @date Classe criada em 28/09/2026
 */
public class Cadastro {

    public static void main(String[] args) {
        
        //Pessoa p, c; //p ->Variável de referencia
       //Pessoa x = new Pessoa("Luan Santana", 35, 85.500f);
        Pessoa pessoa = new Pessoa("Veigh Baby", 27, 300.500f, 1.60f); //1º Classe, 2ºVariavel de referencia 3ºConstrutor
        
        //Instanciação - cria o objeto em memoria
        //p = new Pessoa("Laysla", 20, 77.500f); //Variável recebe o contrutor
       // c = x;
        //x = p;
        //pessoa = x;
        
       // p.exibirDadosPessoa();
       // x.exibirDadosPessoa();
        pessoa.exibirDadosPessoa();
       // c.exibirDadosPessoa();
  
    }//fim do main 
}//fim da classe 
