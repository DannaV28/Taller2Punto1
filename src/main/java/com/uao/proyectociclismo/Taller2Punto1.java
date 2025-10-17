/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.uao.proyectociclismo;

/**
 *
 * @author Danna
 */

import modelo.Competidor;
import modelo.Equipo;
import modelo.Competencia;
import modelo.Ciclista;



public class Taller2Punto1 {
    public static void main(String[] args) {
      
        Ciclista c1 = new Ciclista("Juan Jose", 25, "Colombia", 15, 1.75, 70, "Velocidad");
        Ciclista c2 = new Ciclista("Adrian", 27, "Argentina", 20, 1.81, 75, "Resistencia");
        
     
        Equipo equipo = new Equipo("Colombia", "Colombia", "Seleccion Colombia");
        equipo.agregarCompetidor(c1);
        
       
        Competencia mundial = new Competencia("Mundial Ciclismo Pista 2024");
        

        mundial.agregarParticipante(c1);
        mundial.agregarParticipante(c2, equipo);
        
   
        System.out.println(mundial.generarReporte());
        
       
        c1.actualizarRanking(100);
        System.out.println("Nuevo ranking de " + c1.getNombre() + ": " + c1.getRankingMundial());
        
      
        c2.actualizarRanking(50, 5);
        System.out.println("Nuevo ranking de " + c2.getNombre() + ": " + c2.getRankingMundial());
        
 
        System.out.println("\n" + equipo.obtenerDatosEquipo());
    }
}