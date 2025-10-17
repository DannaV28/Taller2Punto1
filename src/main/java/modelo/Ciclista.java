/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Danna
 */

public class Ciclista extends Competidor {
    private String especialidad;
    
    public Ciclista(String nombre, int edad, String pais, int rankingMundial,
                   double estatura, double peso, String especialidad) {
        super(nombre, edad, pais, rankingMundial, estatura, peso);
        this.especialidad = especialidad;
    }
    
    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
    
    
    public void actualizarRanking(int puntos) {
        if (puntos > 0) {
            this.rankingMundial = this.rankingMundial - (puntos / 10);
        }
    }
    
  
    public void actualizarRanking(int puntos, int bonificacion) {
        if (puntos > 0) {
            for (int i = 1; i <= puntos; i++) {
                if (i % 5 == 0) {
                    this.rankingMundial = this.rankingMundial - 1 + bonificacion;
                }
            }
        }
    }
    
 
    @Override
    public String toString() {
        return super.toString() + ", Especialidad: " + especialidad;
    }
}