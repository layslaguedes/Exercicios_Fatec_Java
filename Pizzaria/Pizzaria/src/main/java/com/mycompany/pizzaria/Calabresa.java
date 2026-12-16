/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pizzaria;
import javax.swing.JOptionPane;

/**
 * classe criada para implementar todos os metodos da interface pizza 
 * @author 2830482511010 - Laysla Guedes
 * Classe criada em 30/11/2026
 */
public class Calabresa implements Pizza {

    @Override
    public void montar() {
        JOptionPane.showMessageDialog(null,"Pizza sabor Calabresa");
        JOptionPane.showMessageDialog(null,"Calabresa, molho de tomate, cebola e azeitonas verdes");
    }

    @Override
    public void assar() {
        JOptionPane.showMessageDialog(null,"Tempo de forno: 15min");
        
    }

    @Override
    public void cobrar() {
        JOptionPane.showMessageDialog(null,"Valor: R$48,00");
        
    }
    
}
