import java.util.Scanner;

public class ConversorDeMoedas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite quanto deseja converter em R$: ");
        double quantia =  scanner.nextDouble();
        double conversao = quantia / 4.93;
        System.out.println("\nTotal em dólares: " + conversao);
    }
}
