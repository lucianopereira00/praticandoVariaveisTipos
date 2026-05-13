public class Livro {
    public static void main(String[] args) {

        String titulo = "Nada Pode Me Ferir";
        String autor = "David Goggins e Adam Skolnick";
        int numPaginas = 320;
        double preco = 50.0;
        char categoria = 'H';

        String descricaoEscolhida = "";

        if(categoria == 'F'){
            descricaoEscolhida = "Ficção";
        }else if(categoria == 'N'){
            descricaoEscolhida = "Não ficção";
        }else if(categoria == 'T'){
            descricaoEscolhida = "Tecnologia";
        }else if(categoria == 'H'){
            descricaoEscolhida = "Historia";
        }else{
            System.out.println("Categoria invalida!");
        }
        System.out.println("Livro cadastrado!\nTitulo : "+titulo + "\nAutor : " + autor +
                                 "\nNumero de paginas : "+ numPaginas + "\nPreço : "+ preco +
                                        "\nCategoria : "+ descricaoEscolhida);
    }
}
