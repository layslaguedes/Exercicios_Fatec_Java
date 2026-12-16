/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pizzaria;
import javax.swing.JOptionPane;
/**
 *classe criada para implementar todos os metodos da interface pizza 
 * @author 2830482511010 - Laysla Guedes
 * classe criada em 30/112/2026
 */
public class Toscana implements Pizza {
      @Override
    public void montar() {
        JOptionPane.showMessageDialog(null,"Pizza sabor Toscana;");
        JOptionPane.showMessageDialog(null,"Musssarela, molho de tomate, azeitona, linguiça toscana, oregano");
        
    }

    @Override
    public void assar() {
        JOptionPane.showMessageDialog(null,"Tempo de forno: 20min");
        
    }

    @Override
    public void cobrar() {
        JOptionPane.showMessageDialog(null,"Valor: R$45,50");
        
    }
    
}
