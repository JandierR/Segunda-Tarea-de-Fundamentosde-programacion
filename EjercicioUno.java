import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

//Ejercicio 1: Evaluación de Riesgo de Entrega de un Sprint

public class EjercicioUno {
    public static void main(String[] args) throws IOException {

        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        int totalStoryPointsPlanificados = 0;
        int velocidadSemanal = 0;
        int semanasRestantes = 0;

        System.out.println("Digite la cantidad de Points a terminar:");
        totalStoryPointsPlanificados = Integer.parseInt(in.readLine());

        System.out.println("Digite la velocidad semanal:");
        velocidadSemanal = Integer.parseInt(in.readLine());

        System.out.println("Digite las semanas restantes:");
        semanasRestantes = Integer.parseInt(in.readLine());

        int capacidad = velocidadSemanal * semanasRestantes;

        if (capacidad >= totalStoryPointsPlanificados) {
            System.out.println("Sprint entregable a tiempo");
        } else{
            System.out.println("Riesgo de retraso en la entrega");
        }
    }
}
