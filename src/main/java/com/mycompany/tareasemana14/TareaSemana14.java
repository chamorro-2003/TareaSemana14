/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */


package com.mycompany.tareasemana14;

import java.util.Scanner;
/**
 *
 * @author Nayely
 */
public class TareaSemana14 {
    
    public static double calcularPromedio (double n1, double n2, double n3){
        double promedio = (n1 + n2+ n3) / 3;
        return promedio;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println ("ingrese la n1: ");
        double n1 = sc.nextDouble ();
        
        System.out.println ("ingrese la n2: ");
        double n2 = sc.nextDouble ();
        
        System.out.println ("ingrese la n3: ");
        double n3 = sc.nextDouble ();
        
        double resultado = calcularPromedio (n1,n2,n3);
        
        System.out.println ("El promedio  es: " + resultado);
        
    }
}
