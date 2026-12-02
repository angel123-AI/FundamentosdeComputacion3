/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nombresarraylist;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.stream.Stream;

class nameCount {
String name;
int count;
   public nameCount (String name) {
       this.name = name;
       this.count = 1;
    }
            public void incrementnCount() {
                this.count++;
            }
            public String getName() {
                return this.name + " (" + this.count + ")";
            }
}
public class NombresArrayList {

       public static void main(String[] args) {
       Path filePath = Paths.get ("C:\\Users\\angel\\OneDrive\\Documentos\\NetBeansProjects\\NombresArrayList\\listado.txt");
       ArrayList<String> nameslist = readNamesFromFile(filePath.toString());
       printNames(nameslist);
    }
    
    
    public static ArrayList<String> readNamesFromFile(String filePath){
        ArrayList<String> names = new ArrayList<>();
        try {
            Stream<String> lines = Files.lines(Paths.get(filePath));
            for (String line : (Iterable<String>) lines::iterator) {
                names.add(line);
            }
            lines.close();
        }catch (IOException e) {
              e.printStackTrace(); 
        }
        return names;
        }
        public static void printNames(ArrayList<String> names) {
            for(String name: names) {
                System.out.print(name);
            }
        }
       public static ArrayList<String> countNames(ArrayList<String> names) {
           ArrayList<nameCount> countedNames = new ArrayList<>();
           int pos = 0;
           for(String name : names) {
            String[] splitName = name.split("");
            boolean found = false;
            for(nameCount nc : countedNames) {
                if (nc.name.equals(splitName[pos])) {
                    nc.incrementCount();
                    found = true;
                    break;
                }
            }
            if(!found) {
                countedNames.add(new nameCount(name));
                
            }
           }
           ArrayList<String> result = new ArrayList<>();
           for(nameCount nc : countedNames) {
               result.add(nc.getName());
           }
           return result;
       }
}
