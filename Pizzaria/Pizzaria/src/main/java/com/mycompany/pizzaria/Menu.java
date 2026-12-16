/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pizzaria;
import javax.swing.JOptionPane;
/**
 * Classe para apresentar um menu de opções para o usuario
 * @author 2830482511010 - Laysla Guedes
 * Classe criada em 30/11/2026
 */
public class Menu {
    Forno forno = new Forno();
    Pizza pizza;
    
    String cardapio;
    int opc;
    
    public Menu(){
    cardapio = "1 - Calabresa\n 2-Frango com Catupiry\n 3-Toscana\n 4-Portuguesa\n 5-Chocolate com Morango \n 6-Caprezi\n 7-Carne Seca\n 8-Atum\n9-Sair";
    opc =0;
    
    opc = Integer.parseInt(JOptionPane.showInputDialog(null, cardapio));
    switch(opc){
        case 1: pizza = new Calabresa();
            break;
        case 2: pizza = new FrangoCatupiry();
            break;
        case 3: pizza = new Toscana();
            break;
        case 4: pizza = new Portuguesa();
            break;
        case 5: pizza = new ChocolateMorango();
            break;
        case 6: pizza = new Caprezi();
            break;
        case 7: pizza = new CarneSeca();
            break;
        case 8: pizza = new Atum();
            break;
        case 9: System.exit(0);
        
        default: JOptionPane.showMessageDialog(null, "Sabor Inexistente");
    }
    forno.preparar(pizza);
    }  
}
