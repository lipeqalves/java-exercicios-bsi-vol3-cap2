/**
 * 1. Modifique as classes Produto e Fornecedor especificadas nos exercícios do
 * capítulo 1 deste volume, para que cada uma delas forneça um construtor onde
 * sejam passados parâmetros para inicializar todos os atributos de cada classe.
 * 
 * 2. Modifique as classes Produto e Fornecedor, fazendo com que todos seus
 * atributos sejam privados. Crie métodos acessores para cada atributo destas
 * classes.
 */

public class Fornecedor {
    private String cnpj;
    private String nome;

    Fornecedor(String cnpj, String nome) {
        this.cnpj = cnpj;
        this.nome = nome;
    }

    public String getCnpj() {
        return cnpj;
    }
    public String getNome() {
        return nome;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
}

