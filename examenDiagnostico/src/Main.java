import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero;
        int suma = 0;
        do {
            System.out.println("Ingresa un numero: ");
            numero = scanner.nextInt();
            suma = suma + numero;
            System.out.println("El numero ingresado fue: "+numero);
        } while(numero != 0);
        System.out.printf("La suma total de los numeros ingresados es: "+suma);
    }
}