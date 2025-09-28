/**
 * 1. Modifique as classes Produto e Fornecedor especificadas nos exercícios do
 * capítulo 1 deste volume, para que cada uma delas forneça um construtor onde
 * sejam passados parâmetros para inicializar todos os atributos de cada classe.
 * 
 * 2. Modifique as classes Produto e Fornecedor, fazendo com que todos seus
 * atributos sejam privados. Crie métodos acessores para cada atributo destas
 * classes.
 * 
 * 4. Modifique a classe Produto, adicionando dois atributos estáticos chamados
 * totalProdutos e numeroProdutos.
 * 
 * 5. Modifique o construtor da classe Produto, fazendo com que, a cada novo
 * produto, a variável estática numeroProdutos seja incrementada de um, e a
 * variável estática totalProdutos seja acrescida com o valor do produto criado.
 *
 * 6. Crie um método estático chamado getMediaValor, que retorna o total
 * acumulado dos valores dos produtos, dividido pelo número de produtos criados.
 * 
 * 8. Crie uma constante na classe Produto chamada VALOR_MAXIMO. Esta constante
 * deve ter o valor de 50000. Modifique a classe TesteProduto e imprima uma
 * mensagem no começo do programa: “O preço máximo de um produto é 50000”.
 * Essa mensagem deve utilizar a constante definida na classe Produto.
 */
public class Produto {
    private int codigo;
    private String nome;
    private float valor;
    private Fornecedor fornecedor;
    
    private static float totalProdutos;
    private static int numeroProdutos;
    public static final float VALOR_MAXIMO = 50000;
    
    Produto (int codigo, String nome, float valor, Fornecedor fornecedor){
        this.codigo = codigo;
        this.nome = nome;
        this.valor = valor;
        this.fornecedor = fornecedor;
        numeroProdutos++;
        totalProdutos = totalProdutos + this.valor;
    }

    static float getMediaValor(){
        if (numeroProdutos == 0) {
            return 0;
        } else {
            return totalProdutos / numeroProdutos;
        }
    }
    public int getCodigo() {
        return codigo;
    }
    public Fornecedor getFornecedor() {
        return fornecedor;
    }
    public String getNome() {
        return nome;
    }
    public float getValor() {
        return valor;
    }
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    public void setFornecedor(Fornecedor fornecedor) {
        this.fornecedor = fornecedor;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setValor(float valor) {
        this.valor = valor;
    }

    void atualizarPreco(float perc) {
         valor = valor * (1 + perc/100);
    }
}
