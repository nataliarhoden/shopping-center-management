public class Shopping {

    private String nome;
    private Endereco endereco;
    private Loja[] lojas;

    public Shopping(String nome, Endereco endereco, int quantLojas) {
        this.nome = nome;
        this.endereco = endereco;
        this.lojas = new Loja[quantLojas];
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public Loja[] getLojas() {
        return lojas;
    }

    public void setLojas(Loja[] lojas) {
        this.lojas = lojas;
    }

    @Override
    public String toString() {
        return ("Shopping: " + nome +
                "Endereço: " + endereco +
                "Quantidade máxima possível de lojas: " + lojas.length);
    }

    public boolean insereLoja(Loja loja) {
        for (int i = 0; i < lojas.length; i++) {
            if (lojas[i] == null) {
                lojas[i] = loja;
                return true;
            }
        }
        return false;
    }

    public boolean removeLoja(String nomeLoja) {
        for (int i = 0; i < lojas.length; i++) {
            if (lojas[i] != null && lojas[i].getNome().equalsIgnoreCase(nomeLoja)) {
                lojas[i] = null;
                return true;
            }
        }
        return false;
    }

    public int quantidadeLojasPorTipo(String tipoLoja) {
        int quantTipo = 0;

        for (int i = 0; i < lojas.length; i++) {
            if (lojas[i] != null) {
                if (tipoLoja.equalsIgnoreCase("Alimentacao") && lojas[i] instanceof Alimentacao) {
                    quantTipo++;
                } else if (tipoLoja.equalsIgnoreCase("Bijuteria") && lojas[i] instanceof Bijuteria) {
                    quantTipo++;
                } else if (tipoLoja.equalsIgnoreCase("Informatica") && lojas[i] instanceof Informatica) {
                    quantTipo++;
                } else if (tipoLoja.equalsIgnoreCase("Vestuario") && lojas[i] instanceof Vestuario) {
                    quantTipo++;
                }
            }
        }
        return quantTipo > 0 ? quantTipo : -1;
    }
    
    public Informatica lojaSeguroMaisCaro() {
        Informatica maisCaro = null;
        double maiorSeguro = 0.0;

        for (int i = 0; i < lojas.length; i++) {
            if (lojas[i] instanceof Informatica) {
                Informatica inf = (Informatica) lojas[i];
                if (inf.getSeguroEletronicos() > maiorSeguro) {
                    maiorSeguro = inf.getSeguroEletronicos();
                    maisCaro = inf;
                }
            }
        }
        return maisCaro;
    }
}
