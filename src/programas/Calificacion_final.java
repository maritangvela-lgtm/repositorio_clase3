import java.util.Scanner;

public class Calificacion_final {

    public static void main(String[] args) {

        String alumno;
        double nota1, nota2, nota3, cf;

        Scanner lectura = new Scanner(System.in);

        System.out.println("Ingrese el nombre del alumno:");
        alumno = lectura.next();

        System.out.print("Ingrese la nota1: ");
        nota1 = lectura.nextDouble();

        System.out.print("Ingrese la nota2: ");
        nota2 = lectura.nextDouble();

        System.out.print("Ingrese la nota3: ");
        nota3 = lectura.nextDouble();

        cf = (nota1 + nota2 + nota3) / 3;

        System.out.printf("La nota final de %s es: %.2f", alumno, cf);
    }
}