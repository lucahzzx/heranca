public class AssistenteTecnico extends Assistente{
    private double bonus;

    public AssistenteTecnico () {

    }
    public AssistenteTecnico (String nome, String endereco, char sexo, int anoContracacao,String especializacao, double bonus) {
        super (nome, endereco, sexo, anoContracacao, especializacao);
        this.bonus = bonus;
    }
    public double getBonus () {
        return bonus;
    }
    public void setBonus () {
        this.bonus = bonus;
    }
}
