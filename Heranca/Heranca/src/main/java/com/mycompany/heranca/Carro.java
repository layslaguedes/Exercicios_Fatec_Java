/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.heranca;

/**
 Descrição: Classe herdeira de veiculo que receberá TODOS os atributos e metodos da superclasse.
 * @author 2830482511010 - Laysla Guedes
 * @since Classe criada em 28/09/2026
 */
public class Carro extends Veiculo { // extends -> palavra chave de herança 
    int volumePortaMalas;
    boolean flex;
    float potencia;
  
    
    //Construtor de carro
    public Carro(String marca, String modelo, String chassi, int valor, int volumePortaMalas, boolean flex, float potencia){
            super(marca, modelo, chassi, valor);
            this.volumePortaMalas = volumePortaMalas;
            this.flex = flex;
            this.potencia = potencia;
           
    }
    //metodo para exibir os dados do carro
   public void exibirDadosCarro(){
        System.out.println(" ");
        System.out.println("Dados do Carro");
       super.exibirDadosVeiculos(); //super -> ter acesso a algo que esta na superclasse
       System.out.println("Volume do Porta Malas: " + volumePortaMalas);
       System.out.println("Motor Flex(S/N): " + (flex?"Sim":"Não"));
       System.out.println("Potencia do motor: " + potencia);
   }
}
