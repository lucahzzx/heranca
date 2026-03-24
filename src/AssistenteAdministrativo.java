public class AssistenteAdministrativo extends Assistente {
    private String turno;
    private double adicionalNoturno;

    public AssistenteAdministrativo () {

    }
    public AssistenteAdministrativo (String nome, String endereco, char sexo, int anoContracacao,String especializacao, String turno, double adicionalNoturno) {
        super (nome, endereco, sexo, anoContracacao, especializacao);
        this.turno = turno;
        this.adicionalNoturno = adicionalNoturno;
    }
    public String getTurno () {
        return turno;
    }
    public double getAdicionalNoturno () {
        return adicionalNoturno;
    }
    public void setTurno (String turno) {
        this.turno = turno;
    }
    public void setAdicionalNoturno (double adicionalNoturno) {
        this.adicionalNoturno = adicionalNoturno;
    }

}
