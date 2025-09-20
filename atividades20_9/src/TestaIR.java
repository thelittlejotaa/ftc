public class TestaIR {
    public static void main(String[] args) {

        PessoaFiscal pf = new PessoaFiscal("mathias", 5000.00, "690.350.130-42", "50.539.518-6");
        PessoaJuridica pj = new PessoaJuridica("joao", 20000.00, "77.394.375/0001-08", "82.296.28-0" );

        System.out.println("Pessoa Física");
        System.out.println("Nome: " + pf.getNome());
        System.out.println("Rendimentos: R$ " + pf.getRendimentos());
        System.out.println("Imposto a pagar: R$ " + pf.calculoIR());

        System.out.println();
        System.out.println("Pessoa Jurídica");
        System.out.println("Nome: " + pj.getNome());
        System.out.println("Rendimentos: R$ " + pj.getRendimentos());
        System.out.println("Imposto a pagar: R$ " + pj.calculoIR());
    }
}

