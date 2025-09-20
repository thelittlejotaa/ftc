import java.time.DayOfWeek;
import java.time.LocalDate;

public class Pedido {
    private int numero;
    private LocalDate dataPedido;
    private double quantidade;
    private double valor;
    private double total;
    public Pedido(int numero, LocalDate dataPedido, double quantidade, double valor) {
        this.numero = numero;
        this.dataPedido = dataPedido;
        this.quantidade = quantidade;
        this.valor = valor;
        this.total = quantidade * valor; 
    }

    public void finalizarPedido() {
        double f = quantidade * valor;
        DayOfWeek diaDaSemana = dataPedido.getDayOfWeek();

        System.out.println("O pedido foi realizado em: " + diaDaSemana);

        if (diaDaSemana == DayOfWeek.SUNDAY) {
            f *= 0.9; 
            System.out.println("Pedido #" + numero + ": Desconto de 10% aplicado por ser domingo.");
        } 
        else {
            System.out.println("Pedido #" + numero + ": Sem desconto.");
        }
        this.total = f;
    }

    public double getTotal() {
        return total;
    }
}

        
        
    
      




