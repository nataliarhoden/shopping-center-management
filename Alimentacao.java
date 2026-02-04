public class Alimentacao extends Loja{
    Data dataAlvara;

     public Alimentacao(String nome, int quantidadeFuncionarios, double salarioBaseFuncionario, Endereco endereco, Data dataFundacao, Data dataAlvara, int quantidadeMaximaProdutos) {
        super(nome, quantidadeFuncionarios, salarioBaseFuncionario, endereco, dataFundacao, quantidadeMaximaProdutos);
        this.dataAlvara = dataAlvara;
    }

   public Data getDataAlvara(){
        return dataAlvara;
   }

   public void setDataAlvara(Data dataAlvara){
        this.dataAlvara = dataAlvara;
   }

   public String toString(){
    return "Nome: " + nome + "\n" + 
            "Quantidade de Funcionários: " + quantidadeFuncionarios + "\n" + 
            "Salário Base: " + salarioBaseFuncionario + "\n" +
            "Endereço: " + endereco +  "\n" +
            "Data de fundação: " + dataFundacao + "\n" +
            "Data de recebimento do alvará: " + dataAlvara + "\n";
   }
}