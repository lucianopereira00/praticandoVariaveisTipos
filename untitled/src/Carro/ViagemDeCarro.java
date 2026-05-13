package Carro;

import java.util.Scanner;

public class ViagemDeCarro {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Para saber o consumo medio digite:");
        System.out.println("Quantos km rodados:");//500
        double kmRodados = sc.nextDouble();
        System.out.println("Quantos litros abastecido:");//50
        double litrosAbastecido = sc.nextDouble();

        System.out.println("Digite a capacidade total do tanque de combustível (litros):");//50 litros
        double capacidadeTanque = sc.nextDouble();
        System.out.println("Digite a quantidade de combustível disponível no momento (litros):"); //50 litros
        double quantidadeDisponivelAgora = sc.nextDouble();
        System.out.println("Digite a distância da viagem planejada (km)");
        double distanciaViagem = sc.nextDouble();
        System.out.println("\n\nTotal em km do percuso completo : "+ distanciaViagem);


        double consumo = kmRodados / litrosAbastecido;
        System.out.println("Consumo medio do seu veiculo : "+ consumo + "km/l");

        double autonomia = consumo * capacidadeTanque;
        System.out.println("Autonomia : "+ autonomia + "km/l\n");

        CapacidadeCarro carro = new CapacidadeCarro();
        carro.setConsumo(consumo);
        carro.setQuantidadeDisponivelAgora(quantidadeDisponivelAgora);
        carro.setDistanciaViagem(distanciaViagem);
        carro.setCapacidadeTanque(capacidadeTanque);
        carro.setKmRodados(kmRodados);
        carro.setLitrosAbastecido(litrosAbastecido);

        carro.verificarAutonomiaViagem();
        sc.close();

    }
}
