package Produto;

import java.util.Scanner;

public class produtoTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o valor do produto escolhido: ");
        double valor = scanner.nextDouble();

        CategoriaProduto categoria = new CategoriaProduto(valor);
        System.out.println(categoria);

    }
}
