public class Vestuario extends Loja{
    boolean produtosImportados;

    public Vestuario(String nome, int quantidadeFuncionarios, double salarioBaseFuncionario, Endereco endereco, Data dataFundacao, boolean produtosImportados, int quantidadeMaximaProdutos) {
        super(nome, quantidadeFuncionarios, salarioBaseFuncionario, endereco, dataFundacao, quantidadeMaximaProdutos);
        this.produtosImportados = produtosImportados;
}

    public boolean getProdutosImportados(){
        return produtosImportados;
    }

    public void setProdutosImportados(boolean produtosImportados){
        this.produtosImportados = produtosImportados;
    }

        public String toString() {
        return "Nome: " + nome + "\n" + 
            "Quantidade de Funcionários: " + quantidadeFuncionarios + "\n" + 
            "Salário Base: " + salarioBaseFuncionario + "\n" +
            "Endereço: " + endereco +  "\n" +
            "Data de fundação: " + dataFundacao + "\n" +
            "Vende produtos importados: " + produtosImportados + "\n";
    }
}
