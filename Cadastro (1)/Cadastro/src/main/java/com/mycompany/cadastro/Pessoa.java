/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cadastro;

/**
 *Descroção: classe para determinar atributos e métodos para objetos de tipo pessoa
 * @author 2830482511010 - Laysla Guedes
 * @date Classe criada em 28/09/2026
 */

public class Pessoa {
    String nome;
    int idade;
    float peso;
    float altura;
    
    //Método Construtor do objeto em memoria 
    
    public Pessoa(String nome, int idade, float peso, float altura) //construtor nao precisa de void 
    {
        this.nome = nome;//palavra chave this
        this.idade = idade;
        this.peso = peso;
        this.altura = altura;
    }
    //método comum para exibir os dados de uma pessoa
    public void exibirDadosPessoa(){
        System.out.println("Nome: " + nome); //+ -> operador para concaquetenar
        System.out.println("Idade: " + idade);
        System.out.println("Peso: " + peso);
        System.out.println("Altura: " + altura);
        
        System.out.println("IMC: " + calcularIMC());
        System.out.println("Classificação: " + classificarIMC());
        
    }
    //Metodo para calcular o imc de uma Pessoa
    public float calcularIMC(){
        return peso / (altura*altura);
    }
    //metodo para classificar o IMC
    public String classificarIMC(){
        float imc = calcularIMC();
        
        if(imc <18.5)
            return "magreza";
        else if (imc < 25)
            return "Peso Normal";
        else if(imc < 30)
            return "Sobrepeso";
        else if (imc < 35)
            return "Obesidade Classe I";
        else if (imc >= 40)
            return "Obesidade Classe II";
        else
            return "Obesidade Classe III";          
    }
    
}//fim da classe
