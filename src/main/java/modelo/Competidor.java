/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Danna
 */

public class Competidor {
    protected String nombre;
    protected int edad;
    protected String pais;
    protected int rankingMundial;
    protected double estatura;
    protected double peso;
    
    public Competidor(String nombre, int edad, String pais, int rankingMundial, 
                     double estatura, double peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.pais = pais;
        this.rankingMundial = rankingMundial;
        this.estatura = estatura;
        this.peso = peso;
    }
    
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getPais() { return pais; }
    public int getRankingMundial() { return rankingMundial; }
    public double getEstatura() { return estatura; }
    public double getPeso() { return peso; }
    
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setEdad(int edad) { this.edad = edad; }
    public void setPais(String pais) { this.pais = pais; }
    public void setRankingMundial(int rankingMundial) { this.rankingMundial = rankingMundial; }
    public void setEstatura(double estatura) { this.estatura = estatura; }
    public void setPeso(double peso) { this.peso = peso; }
    
    public void actualizarRanking(int puntos) {
        if (puntos > 0) {
            this.rankingMundial = this.rankingMundial - (puntos / 10);
        }
    }
    
    public void actualizarRanking(int puntos, int bonificacion) {
        if (puntos > 0) {
            for (int i = 0; i < 1; i++) {
                this.rankingMundial = this.rankingMundial - (puntos / 10) + bonificacion;
            }
        }
    }
    

    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Edad: " + edad + ", Pais: " + pais + 
               ", Ranking: " + rankingMundial + ", Estatura: " + estatura + 
               ", Peso: " + peso;
    }
}