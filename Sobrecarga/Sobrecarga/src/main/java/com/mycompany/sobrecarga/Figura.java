package com.mycompany.sobrecarga;
import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *Classe criada para gerar objetos do tipo Figura e demonstrar o uso do recurso de Sobrecarga de métodos construtores e comuns
 @author Laysla Anizio Guedes 2830482511010
 * Data: 09/11/2026
 */
public class Figura {
    Integer a, b, c, d;
    
    //Construtor para entrada de dados por meio de GUI
    //GUI - Graphical User Interface
    public Figura(){
        int opc;
        String msg;
        while(true){
            a = b = c = d = null;
        opc = 0;
        msg = "1 - Ponto\n2 - Linha\n3 - Triaengulo\n4 - Retangulo\n5 - Sair...";
        
        opc = Integer.parseInt(JOptionPane.showInputDialog(null, msg, "Menu de opções para a criação de uma figura: ", -1));
     
        switch(opc){
            case 1:  this.a = Integer.parseInt(JOptionPane.showInputDialog("A: "));
                break;
            case 2: 
                this.a = Integer.parseInt(JOptionPane.showInputDialog("A: "));
                this.b = Integer.parseInt(JOptionPane.showInputDialog("B: "));
                break;
            case 3: 
                this.a = Integer.parseInt(JOptionPane.showInputDialog("A: "));
                this.b = Integer.parseInt(JOptionPane.showInputDialog("B: "));
                this.c = Integer.parseInt(JOptionPane.showInputDialog("C: "));
                break;
            case 4: 
                this.a = Integer.parseInt(JOptionPane.showInputDialog("A: "));
                this.b = Integer.parseInt(JOptionPane.showInputDialog("B: "));
                this.c = Integer.parseInt(JOptionPane.showInputDialog("C: "));
                this.d = Integer.parseInt(JOptionPane.showInputDialog("D: "));
                break;
            case 5: System.exit(0);
            
            default: JOptionPane.showMessageDialog(null, "Opção Invalida - Verifique");
        }//fim do switch
        exibirFigura();
        
        }//fim do while 
    }//fim do contrutor
    
    //Construtor para um ponto
    public Figura(int a){
        this.a = a;
    }
    
    //Construtor para uma Linha
    public Figura(int a, int b){
        this.a = a;
        this.b = b;
    }
    
    //Construtor para um triangulo
    public Figura (int a, int b, int c){
        this.a = a;
        this.b = b;
        this.c = c;
    }
    
    //Construtor para um triangulo
    public Figura (int a, int b, int c, int d){
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
    }
    //Métodos comuns para exibir os dados das figuras
    
    //método para identificar automaticamente qual o tipo da figura
    public void exibirFigura(){
        if(a != null && b == null && c == null && d == null){
            exibirFigura("Fatec");
        }else if(a != null && b != null && c == null && d == null){
            exibirFigura(5.2f);
        }else if(a != null && b != null && c != null && d == null){
            exibirFigura(true);
        }else{
            exibirFigura(45);
        }
            
       
    }
    
    //Exibir os dados do Ponto
    public void exibirFigura(String x){
        JOptionPane.showMessageDialog(null, "é um ponto de valor: " + a);
        
    }
    
     //Exibir os dados do Linha
    public void exibirFigura(float g){
        JOptionPane.showMessageDialog(null,"Linha de coodenadas " + a + " e " + b);
        
    }
    
    //Exibir os dados do Triangulo
    public void exibirFigura(boolean l){
        JOptionPane.showMessageDialog(null, "Coodenadas do triangulo " + a + " e " + b + " e " + c);
        
    }
    
    //Exibir os dados do Retangulo
    public void exibirFigura(int p){
        JOptionPane.showMessageDialog(null, "Coodenadas do retangulo " + a + " e " + b + " e " + c + " e " + d);
        
    }
    
}//Fim da classe
