
import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * Classe criada para demonstrar treatamento de exceção feito com as clausulas try...Catch...Throws
 * @author 2830482511010 - Laysla Guedes
 * Classe criada em 23/11/2026
 */
public class Divisao {
    int a, b, divi;
    public void realizarDivisao(){
        String numA, numB;
        numA = JOptionPane.showInputDialog("Primeiro número: ");
        numB = JOptionPane.showInputDialog("Segundo número: ");
        
        try{
             a = Integer.parseInt(numA);
             b = Integer.parseInt(numB);
            divi = realizarDivisao(a,b);
            
        System.out.println("Resultado da divisão: " + divi);
        }
        catch(ArithmeticException erro){
            System.out.println("Ocorreu uma exceção do tipo: " + erro.toString());
            System.out.println("\nNão existe divisão por zero!!");
        }
        catch(NumberFormatException erro){
            System.out.println("Digite apenas numeros");
        }
        catch(DivisaoExcecao erro){
            System.out.println("Erro: " + erro.toString);
        }
        catch(Exception erro){
            System.out.println("\nOcorreu uma exceção do tipo: " + erro.toString());
        }
    }
    
    //metodo para realizar a divisão de dois numeros inteiros 
    public int realizarDivisao(int x, int y) throws DivisaoExcecao{
        if (x < y)
            throw new DivisaoExcecao();
        if(x > 100)
            throw new DivisaoExcecao(100);
        if (x < 0 || y < 0)
            throw new DivisaoExcecao("negativos");

        return x/y;
    }
    
}
