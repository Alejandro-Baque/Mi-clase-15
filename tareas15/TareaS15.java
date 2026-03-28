/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tareas15;

/**
 *
 * @author Byron Baque
 */
import java.util.ArrayList;
public class TareaS15 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //crear lista
        ArrayList<Double> notas = new ArrayList<>();

        //calificaciones
        notas.add(12.5);
        notas.add(20.0);
        notas.add(15.0);

        System.out.println("Calificaciones:");

        double suma = 0;

        for (int i = 0; i < notas.size(); i++) {
            System.out.println("nota " + (i + 1) + ": " + notas.get(i));
            suma += notas.get(i);
        }
        
        double promedio = suma / notas.size();

        System.out.println("Promedio: " + promedio);
    }
}
