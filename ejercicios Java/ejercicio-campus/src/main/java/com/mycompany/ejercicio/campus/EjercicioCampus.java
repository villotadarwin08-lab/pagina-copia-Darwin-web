/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio.campus;

/**
 *
 * @author HP
 */import java.util.Scanner;
public class EjercicioCampus {

    public static void main(String[] args) {
        Scanner St=new Scanner(System.in);
        System.out.println("Bienvenidos al estadio el CAMPUS");
        System.out.println("VALORES POR SECTOR");
        System.out.println("A- Norte alta $15.000");
        System.out.println("B- Norte baja $13.000");
        System.out.println("C- Oriental alta $10.000");
        System.out.println("D- Occidental alta $11.000");
        System.out.println("E- Exclusivo $20.000");
        String sector=St.nextLine();
        System.out.println("digite el numero de boletas");
        int num_bol=St.nextInt();
        float pagar=0;
        if(num_bol<0){
            System.out.print("el numero de boletas debe ser positivo");
        }
        else if(sector.equals("A")){
            pagar=15000*num_bol;
        }
        else if(sector.equals("B")){
            pagar=13000*num_bol;
        }
        else if(sector.equals("C")){
            pagar=10000*num_bol;
        }
        else if(sector.equals("D")){
            pagar=11000*num_bol;
        }
        else if(sector.equals("E")){
            pagar=20000*num_bol;
        }
        else{
            System.out.print("sector elejido es invalido");
        }
        
    }
}System.out.Printl("el valor a pagar por las"+pagar);
