package grafos;

public class grafos {
    public static void main(String[] args) {
        // Puedes cambiar aquí las rutas o nombres de tus archivos requeridos
        String[] archivos = {"grafo_salon.txt", "grafo_salon2.txt", "grafo_salon3.txt"};


        for (String rutaArchivo : archivos) {
            System.out.println("\n================================================");
            System.out.println("PROBANDO ARCHIVO: " + rutaArchivo);
            System.out.println("================================================");

            String texto = cargaArchivo(rutaArchivo);
            if (texto.isEmpty()) {
                continue;
            }

            System.out.println("\n--- PROBANDO GRAFO LISTAS ---");
            GrafosListas grafoListas = new GrafosListas(texto);
            grafoListas.display();

            // Nodos de prueba (asegúrate de que existan en el archivo)
            String origen = "Arcangel";
            String destino = "Sergio";

            System.out.println("\n--- PRUEBA RECORRIDO DFS ---");
            grafoListas.DFS(origen, destino);

            System.out.println("\n--- PRUEBA RECORRIDO BFS ---");
            grafoListas.BFS(origen, destino);

            System.out.println("\n--- PRUEBA CAMINO MÁS CORTO ---");
            String resultadoCamino = grafoListas.caminoMasCorto(origen, destino);
            System.out.println(resultadoCamino);
        }
    }

    public static String cargaArchivo(String ruta) {
        String contenido = "";
        try {
            java.io.File archivo = new java.io.File(ruta);
            java.util.Scanner scanner = new java.util.Scanner(archivo);
            while (scanner.hasNextLine()) {
                contenido += scanner.nextLine() + "\n";
            }
            scanner.close();
        } catch (java.io.FileNotFoundException e) {
            System.out.println("Archivo no encontrado: " + ruta);
        }
        return contenido;
    }
}