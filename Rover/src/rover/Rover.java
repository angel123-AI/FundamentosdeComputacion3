/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package rover;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Queue;
import java.util.Deque;
import java.util.ArrayDeque;
import java.util.LinkedList;

/**
 *
 * @author angel
 */
public class Rover {

   
    public static void main(String[] args) {
         String cadena = args.length > 0 ? args[0] : "path1.txt";
        ArrayList<String> lineas = leerArchivo(cadena);
        Queue<String> queue = addtoQueue(lineas);
        travelQueue(queue);
        queue = addToQueue(lineas);
        Deque<String> stack = queueToStack(queue);
        queue = stackToQueue(stack);
        travelQueue(queue);
        
}
    public static Queue<String> stackToqueue(Deque<String> stack){
        Queue<String> queue = new LinkedList<String>();
        while(!stack.isEmpty()){
            String linea = stack.pop();
            if(linea != null){
                queue.add(linea);
            }
        }
        return queue;
    }
    
    public static Deque<String> queueToStack(Queue<String> queue){
        Deque<String> deque = new ArrayDeque();
        while(!queue.isEmpty()){
            String linea = queue.poll();
            if(linea != null){
                deque.push(linea);
            }
        }
        return deque;
    }
   
    public static 
    
                 
 public static void travelQueue(Queue<String> queue){
     while(!queue.isEmpty()){
         String linea = queue.poll();
         if(linea != null){
             linea = linea.trim().toLowerCase();
             if(linea.toUpperCase().equals("A")){
                 System.out.print("^");
             } else if(linea.toUpperCase().equals("D")){
                 System.out.print("V");
             } else if(linea.toUpperCase().equals("S")){
                 System.out.print("-");
             }
         }
     }
 }
   public static Queue<String> addtoQueue(ArrayList<String> lineas){
       Queue<String> queue = new java.util.LinkedList<>();
       for(String linea : lineas) {
           queue.add(linea);
       }
       return queue;
   }
    
    public static ArrayList<String> leerArchivo(String nombreArchivo) {
        ArrayList<String> lineas = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                lineas.add(linea);
            }
        } catch (IOException e) {
            System.err.println("Error al leer el archivo: " + e.getMessage());
        }
        return lineas;
    }
    
}
   
