/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.interfaces;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Classe concreta que implementa TODOS os métodos da interface eletrodomestico
 * @author 2830482511010 - Laysla Guedes
 * Classe criada em 30/11/2026
 */
public class Microondas implements Eletrodomestico{

    @Override
    public void ligar() {
        System.out.println("O microondas foi ligado - luz acesa");
    }
    public void ligar(int tempo){
        ligar();
        for(int i = tempo; i> 0; i--){
            System.out.println(i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                Logger.getLogger(Microondas.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        desligar();
        
    }

    @Override
    public void desligar() {
        System.out.println("O microondas foi desligado - luz apagada");
    }
    
}
