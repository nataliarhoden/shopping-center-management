public class Cosmetico extends Loja{
   double taxaComercializacao;

     public Cosmetico(String nome, int quantidadeFuncionarios, double salarioBaseFuncionario, Endereco endereco, Data dataFundacao, double taxaComercializacao, int quantidadeMaximaProdutos) {
        super(nome, quantidadeFuncionarios, salarioBaseFuncionario, endereco, dataFundacao, quantidadeMaximaProdutos);
        this.taxaComercializacao = taxaComercializacao;
    }

   public double getTaxaComercializacao(){
        return taxaComercializacao;
   }

   public void setTaxaComercializacao(double taxaComercializacao){
        this.taxaComercializacao = taxaComercializacao;
   }

   public String toString(){
    return "Nome: " + nome + "\n" + 
            "Quantidade de Funcionários: " + quantidadeFuncionarios + "\n" + 
            "Salário Base: " + salarioBaseFuncionario + "\n" +
            "Endereço: " + endereco +  "\n" +
            "Data de fundação: " + dataFundacao + "\n" +
            "Taxa de comercialização: " + taxaComercializacao + "\n";
   }

}   