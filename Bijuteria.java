public class Bijuteria extends Loja{
    double metaVendas;

     public Bijuteria(String nome, int quantidadeFuncionarios, double salarioBaseFuncionario, Endereco endereco, Data dataFundacao, double metaVendas, int quantidadeMaximaProdutos) {
          super(nome, quantidadeFuncionarios, salarioBaseFuncionario, endereco, dataFundacao, quantidadeMaximaProdutos);
          this.metaVendas = metaVendas;
}

   public double getMetaVendas(){
        return metaVendas;
   }

   public void setMetaVendas(double metaVendas){
        this.metaVendas = metaVendas;
   }

   public String toString(){
    return "Nome: " + nome + "\n" + 
            "Quantidade de Funcionários: " + quantidadeFuncionarios + "\n" + 
            "Salário Base: " + salarioBaseFuncionario + "\n" +
            "Endereço: " + endereco +  "\n" +
            "Data de fundação: " + dataFundacao + "\n" +
            "Meta de vendas: " + metaVendas + "\n";
   }
}
