import java.util.Scanner;

public class ParOuImpar {
    public static void main(String[] args) {
        System.out.println("Digite um numero para verifica-lo:");
        Scanner scanner = new Scanner(System.in);
        int numero = scanner.nextInt();
        if(numero % 2 == 0){
            System.out.println("O numero e par");
        }else {
            System.out.println("O numero e ímpar");
        }
    }
}
