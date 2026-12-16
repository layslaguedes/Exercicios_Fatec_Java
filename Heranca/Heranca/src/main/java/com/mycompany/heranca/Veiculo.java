package com.mycompany.heranca;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * Descrição: Superclasse para gerar objetos do tipo Veiculo
 * @author 2830482511010 - Laysla Guedes
 * @since Classe criada em 28/09/2026
 */
public class Veiculo {
    String marca;
    String modelo;
    String chassi;
    float valor;
    
    //Construtor do objeto em memoria 
    public Veiculo(String marca, String modelo, String chassi, float valor){
        this.marca = marca;
        this.modelo =  modelo;
        this.chassi = chassi;  
        this.valor = valor;
    }
    //método comum para exibir os dados de um veiculo 
    public void exibirDadosVeiculos(){

        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Chassi: " + chassi);
        System.out.println("Valor: " + valor);
        
    }
    
}
