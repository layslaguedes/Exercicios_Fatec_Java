/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.heranca;

/**
 *
 * @author 2830482511010
 */
public class Moto extends Veiculo {
    int cilindrada;
    String categoria;
    int qtdmarcha;
    boolean partidaeletrica;

    public Moto(String marca, String modelo, String chassi, int valor, int cilindrada, String categoria, int qtdmarcha, boolean partidaeletrica){
        super(marca, modelo, chassi, valor);
        this.cilindrada = cilindrada;
        this.categoria = categoria;
        this.qtdmarcha = qtdmarcha;
        this.partidaeletrica = partidaeletrica; 
    }
    public void exibirDadosMoto(){
         System.out.println(" ");
        System.out.println("Dados da Moto");
        super.exibirDadosVeiculos();
        System.out.println("Cilindrada: " + cilindrada);
        System.out.println("Categoria: " + categoria);
        System.out.println("Quantidade de marcha: " + qtdmarcha);
        System.out.println("Partida Eletrica?: " + (partidaeletrica?"Sim":"Não"));
    }
    }
    
