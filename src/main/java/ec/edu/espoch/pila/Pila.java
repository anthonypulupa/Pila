/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.espoch.pila;

/**
 *
 * @author anthony
 */
public class Pila {

   private Nodo cima;
   private int tamaño;
   
   public Pila() {
       this.cima = null;
       this.tamaño = 0;
   }
   
   public void push (int dato){
       Nodo nuevoNodo = new Nodo(dato);
       nuevoNodo.siguiente = cima;
       cima = nuevoNodo;
       tamaño++;
   }
   
   public int pop() {
   
       int dato = cima.getDato();
       cima = cima.siguiente;
       tamaño--;
       return dato;
   }
   
   public int peesk() {
       
       return cima.getDato();
       }
   }
   
