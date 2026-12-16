/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.heranca;

/**
Descrição: ...
 * @author 2830482511010 - Laysla Guedes
 * @since Classe criada em 28/09/2026
 */
public class Caminhao extends Veiculo {
    int tara;
    int eixos;
    float altura;
    int comprimento;
    String carroceria;
    
    //Construtor
    public Caminhao(String marca, String modelo, String chassi, int valor,int tara, int eixos, float altura, int comprimento, String carroceria){
         super(marca, modelo, chassi, valor);
         this.tara = tara;
         this.eixos = eixos;
         this.altura = altura;
         this.comprimento = comprimento;
         this.carroceria = carroceria;    
    }
    public void exibirDadosCaminhao(){
         System.out.println(" ");
        System.out.println("Dados do Caminhão");
        super.exibirDadosVeiculos();
        System.out.println("Tara: " + tara);
        System.out.println("Quantidade de Eixos: " + eixos);
        System.out.println("Altura: " + altura);
        System.out.println("Comprimento: " + comprimento);
        System.out.println("Carroceria: " + carroceria);
    }
}
