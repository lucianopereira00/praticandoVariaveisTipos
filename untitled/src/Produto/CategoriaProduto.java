package Produto;

public class CategoriaProduto {

    private double preco;

    public CategoriaProduto(double preco){
        this.preco = preco;

        if(preco <= 50){
            System.out.println("Econômico");
        }else if(preco > 50 && preco <= 200){
            System.out.println("Intermediário");
        }else{
        System.out.println("Premium");
        }

    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }
}
