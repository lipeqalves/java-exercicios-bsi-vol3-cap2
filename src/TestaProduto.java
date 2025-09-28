/**
 * 3. De acordo com as modificações realizadas, a classe TesteProduto continua
 * compilando? Se não, quais são os erros apresentados. Explique cada um deles.
 * Altere a classe TesteProduto para que a mesma volte a funcionar, de acordo
 * com as mudanças realizadas nos exercícios 1 e 2 deste capítulo.
 * 
 * 7. Modifique a classe TesteProduto e apresente o resultado do método estático
 * getMediaValor em dois momentos. Antes da criação de qualquer produto, e
 * depois da criação dos três produtos especificados nos exercícios do capítulo
 * 1. Obs:
 * Note que antes da criação de qualquer objeto, o valor de numeroProdutos será
 * igual a zero. Neste caso, a tentativa da divisão de um número por zero
 * resultará em
 * erro. Você deve tratar esta situação.
 * 
 * 8. Crie uma constante na classe Produto chamada VALOR_MAXIMO. Esta constante
 * deve ter o valor de 50000. Modifique a classe TesteProduto e imprima uma
 * mensagem no começo do programa: “O preço máximo de um produto é 50000”.
 * Essa mensagem deve utilizar a constante definida na classe Produto.
 */
public class TestaProduto {
    public static void main(String[] args) {
        System.out.println("O preço máximo de um produto é " + Produto.VALOR_MAXIMO);
        System.out.println("Média antes da criação: " + Produto.getMediaValor());

        Fornecedor fornecedor1 = new Fornecedor("1234321", "Zé Maria");
        Fornecedor fornecedor2 = new Fornecedor("543212345", "Zé Maria");

        Produto produto1 = new Produto(1, "TV LCD", 3500f, fornecedor1);
        Produto produto2 = new Produto(2, "Notebook", 2000f, fornecedor2);
        Produto produto3 = new Produto(3, "Impressora", 232f, fornecedor2);


       // produto1.atualizarPreco(15);
      //  produto2.atualizarPreco(15);

        System.out.println("Produto     | Codigo | Valor | Fornecido Por | CNPJ");
        System.out.println("----------------------------------------------------------");
        System.out.printf("%-12s| %-7d| %-6.2f| %-14s| %s%n",
        produto1.getNome(), produto1.getCodigo() , produto1.getValor(),
        produto1.getFornecedor().getNome(), produto1.getFornecedor().getCnpj() );
        System.out.printf("%-12s| %-7d| %-6.2f| %-14s| %s%n",
        produto2.getNome(), produto2.getCodigo(), produto2.getValor(),
        produto2.getFornecedor().getNome(), produto2.getFornecedor().getCnpj());
        System.out.printf("%-12s| %-7d| %-6.3f| %-14s| %s%n",
        produto3.getNome(), produto3.getCodigo(), produto3.getValor(),
        produto3.getFornecedor().getNome(), produto3.getFornecedor().getCnpj());

        System.out.println("Média antes da criação: " + Produto.getMediaValor());
    }
}
