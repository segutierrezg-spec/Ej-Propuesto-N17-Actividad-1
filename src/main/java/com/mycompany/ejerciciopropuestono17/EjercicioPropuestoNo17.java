/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejerciciopropuestono17;

/**
 *
 * @author sebas
 */
public class EjercicioPropuestoNo17 {

    public static void main(String[] args) {
        double radio=3;
        double longitud_circunferencia=Calculos.Calcular_longitud_circunferencia(radio);
        double area_circulo=Calculos.Calcular_area(radio);
        System.out.println("Area del circulo "+area_circulo);
        System.out.println("Longitud de la circunferencia "+longitud_circunferencia);
    }
}
