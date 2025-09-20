public class PessoaJuridica extends ImpostoDeRenda {
    private String cnpj;
    private String inscEstadual;
    public PessoaJuridica(String nome, double rendimentos, String cnpj, String inscEstadual) {
        super(nome, rendimentos);
        this.cnpj = cnpj;
        this.inscEstadual = inscEstadual;
    }
        @Override
        public double calculoIR() {
            return rendimentos * 0.15;
        }
    }
    