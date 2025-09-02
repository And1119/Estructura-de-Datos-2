import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LeeCSV {
    public static void main(String[] args) {
        String archivo = "datos.csv";
        String linea;
        int contadorEstudiantes = 0;
        int sumaEdades = 0;
        int totalEdades = 0;
        int estudiantesConNota90 = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            br.readLine();

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");

                String nombre = datos[0];
                int edad = Integer.parseInt(datos[1].trim());
                int nota = Integer.parseInt(datos[2].trim());

                contadorEstudiantes++;

                if (nota >= 90) {
                    estudiantesConNota90++;
                }

                sumaEdades += edad;
                totalEdades++;
            }

            double promedioEdad = (totalEdades > 0) ? (double) sumaEdades / totalEdades : 0;

            System.out.println("Total de estudiantes: " + contadorEstudiantes);
            System.out.println("Estudiantes con nota >= 90: " + estudiantesConNota90);
            System.out.println("Promedio de edad: " + promedioEdad);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
