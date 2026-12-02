/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pruebalinkedlist;

class Student {
    String name;
    int score;
    Student next;
    
    public Student(String name, int score) {
        this.name = name;
        this.next = null;
        this.score = score;
    }
}
    class LnkdLst {
        Student head;
        public LnkdLst() 
        {
    this.head = null;
    
        }
    //Agrega un nuevo estudiante al final de la lista
    public void add(String name,int score) {
        Student newStudent = new Student(name,score);
        if(head == null) {
            head = newStudent;
            Student tail = newStudent;
        } else {
        tail.next = newStudent;
        tail = newStudent;
        this.index;       
      
       }
    
       
        Student current = head;
        while(current.next !=null) {
           current = current.next;  
        }   
        current.next = newStudent;
    }
    public void print() {
        Student current = this.head;
        while(current !=null) {
            System.out.println(current.name + " - " + current.score);
            current = current.next;
        }
    }
    public Student retrieve(String searchName) {
        Student current = this.head;
        while(current !=null) {
            if (current.name.equals(searchName))
            { return current;  }
            current = current.next;
            }
            return null;
        
    }
    public void remove(int n){
       if (head == null) { return; }
       if(n < 0) { return; }
       int index = 0;
       Student current = head;
       while(current !=null && index < (n-1)) {
           current = current.next;
           index++;
       }
       if (current==null) || current.next == null) {
        return;
       } 
       current.next = current.next.next;
     }
  }
    

public class pruebaLinkedList {
    
    public static void main(String[] args) {
        LnkdLst lista = new LnkdLst();
        lista.add("Linus",90);
        lista.add("ada", 95);
        lista.add("Paul", 70);
        lista.print();
        Student notfound = lista.retrieve("ada");
        if(notfound != null) {
            System.out.println("Found" + notfound.name + "score" + notfound.score);
        }
        lista.remove(2);
        lista.print();
        }
    }

     

