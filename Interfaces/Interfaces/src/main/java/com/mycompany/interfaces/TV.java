package com.mycompany.interfaces;

import java.util.logging.Level;
import java.util.logging.Logger;


/**
 *  Classe concreta que implementa TODOS os metodos da interface eletrodomestico
 * @author 2830482511010 - Laysla Guedes
 * Classe criada em 30/11/2026
 */
public class TV implements Eletrodomestico{
    String marca;
    int polegadas;
    
    public TV(String marca, int polegadas){
        this.marca = marca;
        this.polegadas = polegadas;
    }
    
    //metodo para que a tv seja desligada depois de um decorrido tempo
    
    public void soneca(int tempo){
        while(tempo > 0)
            try {
                System.out.println("Timer " + tempo);
                Thread.sleep(1000);
                tempo--;
            } catch (InterruptedException ex) {
                Logger.getLogger(TV.class.getName()).log(Level.SEVERE, null, ex);
            }
    }

    @Override
    public void ligar() {
        System.out.println("A TV " + marca + " foi ligada");
        
    }

    @Override
    public void desligar() {
        System.out.println("A TV " + marca + " foi desligada");
    }
    
    
    
}
