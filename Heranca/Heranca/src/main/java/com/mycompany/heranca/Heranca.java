/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.heranca;

/**
 *Descrição: ...
 * @author 2830482511010 - Laysla Guedes
 * @since Classe criada em 28/09/2026
 */
public class Heranca {

    public static void main(String[] args) {
        Veiculo v = new Veiculo("Fiat", "Mobi", "XPTO2467",85000);
        Carro car = new Carro("Volks","polo","XPTO2467",85000,350,false,1.4f);
        Caminhao cam = new Caminhao ("Volks", "Meteor","XPTO2467",250000,87,4,3.90f,30,"Baú simples");
        Moto mot = new Moto ("Honda", "Hornet", "XPTO2467", 100000, 1000, "Naked",6,true);
        
        v.exibirDadosVeiculos();
        car.exibirDadosCarro();
        cam.exibirDadosCaminhao();
        mot.exibirDadosMoto();
       
    }//fim do main
}//fim da classe 
