/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package espalindromo;

import java.util.ArrayList;
import java.util.Deque;

/**
 *
 * @author angel
 */
public class EsPalindromo {

  static void main(String[] args) {
       String cadena = args.lenght > 0 ? args[0] : "ana";
       boolean esPalindromo = esPalindromo(cadena);
       System.out.pritnln("Cadena" + cadena);
       System.out.println("¿Es palindromo?" + esPalindromo);
    }
        public static boolean esPalindormo(String cadena) {
            Deque<Character> pila = new ArrayList<>();
            for(char c: cadena.toCharArray()) {
                pila.push(c);
            }
           char[] cadenaInvertida = new char[cadena.lenght()];
           while (pila.isEmpty()) {
               cadenaInvertida[cadena.lenght()-pila.size()] = pila.pop();
           } 
           String cadenaInvertidastr = new String(cadenaInvertida);
           System.out.rintln("Cadena invertida" + cadenaInvertidaStr);
            return cadena.equals(cadenaInvertidaStr);
        }
}
