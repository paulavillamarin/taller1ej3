import java.util.Scanner;

public class PruebaFecha {
    public static void main(String[] args) {
           Scanner scanner= new Scanner(System.in);

            System.out.println("Ingrese el mes de la fecha 1: ");
            int mes1 = scanner.nextInt();
            System.out.println("Ingrese el dia de la fecha 1: ");
            int dia1 = scanner.nextInt();
            System.out.println("Ingrese el año de la fecha 1: ");
            int año1 = scanner.nextInt();

            System.out.println("Ingrese el mes de la fecha 2: ");
            int mes2 = scanner.nextInt();
            System.out.println("Ingrese el dia de la fecha 2: ");
            int dia2 = scanner.nextInt();
            System.out.println("Ingrese el año de la fecha 2: ");
            int año2 = scanner.nextInt();

            Fecha fecha1 = new Fecha(mes1, dia1, año1);
            Fecha fecha2 = new Fecha(mes2, dia2, año2);

            fecha1.mostrarFecha();
            fecha2.mostrarFecha();

    }
}