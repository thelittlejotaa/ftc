public class PessoaFiscal extends ImpostoDeRenda {
    private String cpf;
    private String rg;
    public PessoaFiscal(String nome, double rendimentos, String cpf, String rg) {
        super(nome, rendimentos);
        this.cpf = cpf;
        this.rg = rg;
    }
    @Override
    public double calculoIR() {
        return rendimentos * 0.12;
    }
}
    
    

