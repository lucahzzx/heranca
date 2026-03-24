public class Funcionario {
    private String nome;
    private String endereco;
    private char sexo;
    private int anoContracacao;

    public Funcionario () {

    }

    public Funcionario (String nome, String endereco, char sexo, int anoContracacao) {
        this.nome = nome;
        this.endereco = endereco;
        this.sexo = sexo;
        this.anoContracacao = anoContracacao;

    }

    public String getNome () {
        return nome;
    }
    public String getEndereco () {
        return endereco;
    }
    public char getSexo () {
        return sexo;
    }
    public int getAnoContracacao () {
        return anoContracacao;
    }
    public void setNome (String nome) {
        this.nome = nome;
    }
    public void setEndereco (String  endereco) {
        this.endereco = endereco;
    }
    public void setSexo (char sexo) {
        this.sexo = sexo;
    }
    public void setAnoContracao (int anoContracacao) {
        this.anoContracacao = anoContracacao;
    }
}
