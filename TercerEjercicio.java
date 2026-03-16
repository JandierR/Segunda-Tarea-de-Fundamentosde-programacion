import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class TercerEjercicio {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        int añosExperiencia;
        String tipoCertificacionCiberseguridad = "";
        String nivelClearanceSeguridad = "";
        String experienciaDatosSensibles = "";
        String nivelIngles = "";
        String nivelAcademico = "";
        String resultadoVerificacionAntecedentesLegales = "";
        int edad = 0;
        String disponibilidadReubicacionGeografica = "";
        String disponibilidadHorariaJornadaExtendidas = "";
        int puntos = 0;


        System.out.println("Digite los años de experiencia: ");
        añosExperiencia = Integer.parseInt(in.readLine());

        if (añosExperiencia < 5) {
            System.out.println("El perfil no es candidato porque posee menos de 5 años de experiencia");
            return;
        }

        System.out.println("""
                Resultado de verificacion de antecendentes legales:
                -Aprobado
                -Rechazado""");
        resultadoVerificacionAntecedentesLegales = in.readLine();

        if (resultadoVerificacionAntecedentesLegales.equalsIgnoreCase("rechazado")) {
            System.out.println("El perfil no es candidato porque el resultado de antecedentes legales fue RECHAZADO");
            return;
        }

        System.out.println("""
                Digite su nivel de clearance de seguridad:
                -Alto
                -Medio
                -Bajo
                """);
        nivelClearanceSeguridad = in.readLine();

        if (nivelClearanceSeguridad.equalsIgnoreCase("bajo")) {
            System.out.println("El perfil no es candidato porque si nivel Clearance es BAJO");
        }
          else {

            System.out.println("""
                Ha trabajado anteriormente en proyectos con datos sensibles?
                -Si
                -No
                """);
            experienciaDatosSensibles = in.readLine();

            System.out.println("""
                Que tipo de certificacion de ciberseguridad posee?
                -Ninguno
                -CompTIA
                -CEH
                -CISM
                -CISSP
                """);
            tipoCertificacionCiberseguridad = in.readLine();

            System.out.println("""
                Digite su nivel de ingles tecnico:
                -Basico
                -Intermedio
                -Avanzado
                """);
            nivelIngles = in.readLine();

            System.out.println("""
                Digite su nivel academico: 
                -Diplomado
                -Bachiller
                -Licenciatura
                -Maestria
                -Doctorado
                """);
            nivelAcademico = in.readLine();


            System.out.println("Digite su edad:");
            edad = Integer.parseInt(in.readLine());

            System.out.println("""
                Esta usted disponible para reubicacion geografica?
                -Si
                -No""");
            disponibilidadReubicacionGeografica = in.readLine();

            System.out.println("""
                Esta usted disponible para jornadas extendidas?
                -Si
                -No""");
            disponibilidadHorariaJornadaExtendidas = in.readLine();

            if (añosExperiencia >= 5 && añosExperiencia < 10) {
                puntos += 2;
            } else if (añosExperiencia >= 10) {
                puntos += 3;
            }

            if (tipoCertificacionCiberseguridad.equalsIgnoreCase("CompTIA")) {
                puntos += 1;
            } else if (tipoCertificacionCiberseguridad.equalsIgnoreCase("CISM") || tipoCertificacionCiberseguridad.equalsIgnoreCase("CEH")) {
                puntos += 2;
            } else if (tipoCertificacionCiberseguridad.equalsIgnoreCase("CISSP")) {
                puntos += 3;
            }

            if (experienciaDatosSensibles.equalsIgnoreCase("Si")) {
                puntos += 1;
            } else if (experienciaDatosSensibles.equalsIgnoreCase("No")) {
                puntos += 0;
            }

            if (nivelClearanceSeguridad.equalsIgnoreCase("Alto")) {
                puntos += 3;
            } else if (nivelClearanceSeguridad.equalsIgnoreCase("medio")) {
                puntos += 1;
            }

            if ((nivelIngles.equalsIgnoreCase("avanzado") && (nivelAcademico.equalsIgnoreCase("licenciatura") || nivelAcademico.equalsIgnoreCase("Maestria") || nivelAcademico.equalsIgnoreCase("doctorado")))) {
                puntos += 2;
            } else if ((nivelIngles.equalsIgnoreCase("intermedio") && (nivelAcademico.equalsIgnoreCase("bachillerato") || nivelAcademico.equalsIgnoreCase("Licenciatura") || nivelAcademico.equalsIgnoreCase("Maestria") || nivelAcademico.equalsIgnoreCase("Doctorado")))) {
                puntos += 1;
            }

            if (resultadoVerificacionAntecedentesLegales.equalsIgnoreCase("Aprobado")) {
                puntos += 1;
            }

            if (edad >= 25 && disponibilidadHorariaJornadaExtendidas.equalsIgnoreCase("Si")) {
                puntos += 2;
            } else if (edad >= 25 || disponibilidadHorariaJornadaExtendidas.equalsIgnoreCase("Si")) {
                puntos += 1;
            }

            if ((disponibilidadReubicacionGeografica.equalsIgnoreCase("Si") && ((nivelAcademico.equalsIgnoreCase("Maestria")) || nivelAcademico.equalsIgnoreCase("Doctorado")))) {
                puntos += 2;
            }

            if (puntos >= 9) {
                System.out.println("Perfil aprobado para proyecto de alta seguridad, su puntaje es = " + puntos);
            } else if (puntos == 7 || puntos == 8) {
                System.out.println("Requiere validacion adicional por comite tecnico, su puntaje es = "  + puntos);
            } else if (puntos == 5 || puntos == 6) {
                System.out.println("Requiere validacion adicional por idioma o experiencia, su puntaje es = " + puntos);
            } else if (puntos < 5) {
                System.out.println("Perfil no cumple con los requisitos para proyectos de alta seguridad, su puntaje es = " + puntos);
            }
        }
    }
}

