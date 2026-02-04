public class Informatica extends Loja{
   double seguroEletronicos;

     public Informatica(String nome, int quantidadeFuncionarios, double salarioBaseFuncionario, Endereco endereco, Data dataFundacao, double seguroEletronicos, int quantidadeMaximaProdutos) {
          super(nome, quantidadeFuncionarios, salarioBaseFuncionario, endereco, dataFundacao, quantidadeMaximaProdutos);
          this.seguroEletronicos = seguroEletronicos;
}

   public double getSeguroEletronicos(){
        return seguroEletronicos;
   }

   public void setSeguroEletronicos(double seguroEletronicos){
        this.seguroEletronicos = seguroEletronicos;
   }

   public String toString(){
    return "Nome: " + nome + "\n" + 
            "Quantidade de Funcionários: " + quantidadeFuncionarios + "\n" + 
            "Salário Base: " + salarioBaseFuncionario + "\n" +
            "Endereço: " + endereco +  "\n" +
            "Data de fundação: " + dataFundacao + "\n" +
            "Valor do Seguro: " + seguroEletronicos + "\n";
   }
}