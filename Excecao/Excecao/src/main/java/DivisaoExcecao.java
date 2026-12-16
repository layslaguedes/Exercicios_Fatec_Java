/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *Classe para tratamento expecifico do metodo realizarDivisao
 * @author 2830482511010 - Laysla Guedes
 * Classe criada em 23/11/2026
 */
class DivisaoExcecao extends Exception {

    String toString;
    
    public DivisaoExcecao(){
        super("\nO segundo numero não pode maior que o primeiro!!");
    }
    
    public DivisaoExcecao(int i){
        super ("O primeiro numero não pode ser miort do que 100!!");
    }
    public DivisaoExcecao(String s){
        super("Os números não podem ser " + s);
        
    }
    
}
