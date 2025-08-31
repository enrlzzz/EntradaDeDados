package main;

import java.util.Scanner;

public class EntradaDeDados {
    public static void main(String[] args) {
        
    
    
    Scanner sc  = new Scanner(System.in);
    
//    O PROGRAMA COMEÇOU COM A ENTRADA DE DADOS
    double x;
    x = sc.nextDouble(); 
    
//        MESMO ENTRANDO OS DADOS COM " , " O PRINTLN INTERPRETA QUALQUER LOCALIDADE
        System.out.println("Você digitou: "+x);
    
    
    
    
//    O COMANDO SC.CLOSE(); ELE ENCERRA A ENTRADA DE DADOS
    sc.close();
    }
}
