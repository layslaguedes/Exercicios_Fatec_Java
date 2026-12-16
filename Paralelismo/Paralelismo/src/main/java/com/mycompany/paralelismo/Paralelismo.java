/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.paralelismo;

/**
 *Classe para instanciar as Threads
 * @author 2830482511010 - Laysla Guedes
 * Classe criada em 07/12/2026
 */
public class Paralelismo {

    public static void main(String[] args) {
        Threads t1, t2, t3, t4;
        
        while(true){
        t1 = new Threads ("Fatec Santana de Parnaiba");
        t2 = new Threads ("Laysla Guedes");
        t3 = new Threads ("Estou estragada");
        t4 = new Threads ("CHUVAAAA");
        
        t1.start();
        t2.start();
        t3.start();
        t4.start();
        }
       
    }
}
