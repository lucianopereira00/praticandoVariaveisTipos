package Carro;

public class CapacidadeCarro {

    private double consumo;
    private double quantidadeDisponivelAgora;
    private double litrosAbastecido;
    private double kmRodados;
    private double capacidadeTanque;
    private double distanciaViagem;

    public CapacidadeCarro() {
    }

    public void verificarAutonomiaViagem() {
        double kmPermitidos = this.consumo * this.quantidadeDisponivelAgora;

        if (kmPermitidos >= this.distanciaViagem) {
            System.out.println("Você tem combustível suficiente para realizar a viagem!");
        } else {
            System.out.println("Você precisará abastecer para realizar a viagem!");
        }
    }

    public double getConsumo() {
        return consumo;
    }

    public void setConsumo(double consumo) {
        this.consumo = consumo;
    }

    public double getDistanciaViagem() {
        return distanciaViagem;
    }

    public void setDistanciaViagem(double distanciaViagem) {
        this.distanciaViagem = distanciaViagem;
    }

    public double getCapacidadeTanque() {
        return capacidadeTanque;
    }

    public void setCapacidadeTanque(double capacidadeTanque) {
        this.capacidadeTanque = capacidadeTanque;
    }

    public double getKmRodados() {
        return kmRodados;
    }

    public void setKmRodados(double kmRodados) {
        this.kmRodados = kmRodados;
    }

    public double getLitrosAbastecido() {
        return litrosAbastecido;
    }

    public void setLitrosAbastecido(double litrosAbastecido) {
        this.litrosAbastecido = litrosAbastecido;
    }

    public double getQuantidadeDisponivelAgora() {
        return quantidadeDisponivelAgora;
    }

    public void setQuantidadeDisponivelAgora(double quantidadeDisponivelAgora) {
        this.quantidadeDisponivelAgora = quantidadeDisponivelAgora;
    }
}
