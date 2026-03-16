import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class SegundoEjercicio {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        int codigoRol = 0;

        System.out.println("Digite el codigo numero de su rol tecnico:");
        codigoRol = Integer.parseInt(in.readLine());

            if (codigoRol == 1) {
                System.out.println("Licencia premium para pruebas de API y acceso a entornos de staging");
            }
            if (codigoRol == 2) {
                System.out.println("Bonificación para certificaciones en frameworks modernos y bibliotecas de diseño.");
            }
            if (codigoRol == 3) {
                System.out.println("Permiso para administrar infraestructura y acceso a paneles de CI/CD.");
            }
            if (codigoRol == 4) {
                System.out.println("Licencia profesional para pruebas automatizadas y prioridad en asignación de pruebas.");
            }
            if (codigoRol == 5) {
                System.out.println("Espacio exclusivo en clúster y acceso a datos históricos.");
            }
            if (codigoRol == 6) {
                System.out.println("Créditos en plataformas de entrenamiento de modelos y uso de GPU.");
            } if (codigoRol < 1 || codigoRol > 6 ){
            System.out.println("Rol técnico no válido");
            }
    }
}
