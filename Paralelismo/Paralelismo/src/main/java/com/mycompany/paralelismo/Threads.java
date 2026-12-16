/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.paralelismo;

/**
 * Classe criada para gerar uma thread
 * @author 2830482511010 - Laysla Guedes
 * Classe criada em 07/12/2026
 */
public class Threads extends Thread {
    int sleepTime;

    public Threads(String nome) {
        super(nome);
        sleepTime = (int) (Math.random() * 15000);
        System.out.println("A Thread " + getName() + " vai dormir por " + sleepTime + " ms");
    }

    @Override
    public void run() {
        System.out.println("A Thread " + getName() + " foi dormir...");
        try {
            Thread.sleep(sleepTime);
            System.out.println("A Thread " + getName() + " ACORDOU");
        } catch (InterruptedException ex) {
            System.out.println("A Thread " + getName() + " foi interrompida");
        }
    }
}