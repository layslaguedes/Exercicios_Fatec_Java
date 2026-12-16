/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pizzaria;
import javax.swing.JOptionPane;

/**
 *Classe que imlementa os metodos da interface pizza 
 * @author 2830482511010 - Laysla Guedes
 * Classe criada em 30/11/2026
 */
public class Portuguesa implements Pizza{
    
    @Override
    public void montar() {
        JOptionPane.showMessageDialog(null,"Pizza sabor Portuguesa");

        JOptionPane.showMessageDialog(null,"presunto, ovos cozidos, cebola, azeitonas e queijo muçarela molho de tomate");
        
    }

    @Override
    public void assar() {
        JOptionPane.showMessageDialog(null,"Tempo de forno: 20min");
        
    }

    @Override
    public void cobrar() {
        JOptionPane.showMessageDialog(null,"Valor: R$55,00");
        
    }
    
    
}
