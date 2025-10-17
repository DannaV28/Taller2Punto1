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

public class Equipo extends Competidor {
    private String nombreEquipo;
    private ArrayList<Competidor> competidores;
    
    public Equipo(String nombre, String pais, String nombreEquipo) {
        super(nombre, 0, pais, 0, 0, 0);
        this.nombreEquipo = nombreEquipo;
        this.competidores = new ArrayList<>();
    }
    
    public String getNombreEquipo() { return nombreEquipo; }
    public void setNombreEquipo(String nombreEquipo) { this.nombreEquipo = nombreEquipo; }
    
    public void agregarCompetidor(Competidor c) {
        competidores.add(c);
    }
    
    
    public void actualizarRanking(int puntos) {
        if (puntos > 0) {
            this.rankingMundial = this.rankingMundial - puntos;
        }
    }
    
  
    public void actualizarRanking(int puntos, int bonificacion) {
        if (puntos > 0) {
            for (int i = 0; i < competidores.size(); i++) {
                if (competidores.get(i) != null) {
                    this.rankingMundial = this.rankingMundial - (puntos / competidores.size()) + bonificacion;
                }
            }
        }
    }
    
    public String obtenerDatosEquipo() {
        String datos = "Equipo: " + nombreEquipo + "\nCompetidores: ";
        for (Competidor c : competidores) {
            datos += c.getNombre() + ", ";
        }
        return datos;
    }
    
 
    @Override
    public String toString() {
        return super.toString() + ", Equipo: " + nombreEquipo;
    }
}