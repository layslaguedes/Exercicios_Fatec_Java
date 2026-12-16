/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pizzaria;

/**
 * Obhjeto polimorfico Forno que prepara TODO e QUALQUER tipo de Pizza
 * @author 2830482511010 - Laysla Guedes
 * Classe criada em 30/11/2026
 */
public class Forno {
    public void preparar(Pizza pizza){
        pizza.montar();
        pizza.assar();
        pizza.cobrar();
    }
    
}
