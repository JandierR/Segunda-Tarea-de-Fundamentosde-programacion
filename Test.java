import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Test {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        int añosExperiencia = 0;

        int puntos = 0;


        System.out.println("Digite los años de experiencia: ");
        añosExperiencia = Integer.parseInt(in.readLine());

        if (añosExperiencia >= 5 && añosExperiencia < 10) {
            puntos += 2;
        } else if (añosExperiencia >= 10) {
            puntos += 3;
        }
        System.out.println(puntos);
    }
}
