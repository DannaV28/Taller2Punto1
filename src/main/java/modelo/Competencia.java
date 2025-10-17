 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Danna
 */

import java.util.ArrayList;

public class Competencia {
    private String nombreEvento;
    private ArrayList<Competidor> participantes;
    
    public Competencia(String nombreEvento) {
        this.nombreEvento = nombreEvento;
        this.participantes = new ArrayList<>();
    }
    
    public String getNombreEvento() { return nombreEvento; }
    public void setNombreEvento(String nombreEvento) { this.nombreEvento = nombreEvento; }
    
 
    public void agregarParticipante(Competidor c) {
        participantes.add(c);
    }
    
   
    public void agregarParticipante(Competidor c1, Competidor c2) {
        if (c1 != null) {
            if (c2 != null) {
                participantes.add(c1);
                participantes.add(c2);
            }
        }
    }
    
    public String generarReporte() {
        String reporte = "-- " + nombreEvento + " --\n";
        for (Competidor c : participantes) {
            reporte += c.toString() + "\n";
        }
        return reporte;
    }
    
    @Override
    public String toString() {
        return "Competencia: " + nombreEvento;
    }
}