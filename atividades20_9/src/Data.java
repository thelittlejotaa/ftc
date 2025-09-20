import java.time.LocalDate;
public class Data {
    public static void main(String[] args) {
        Data d1 = new Data(2025);
        Pedido p2 = new Pedido(2, LocalDate.of(2025, 9, 20), 1, 100.0); 
        Pedido p3 = new Pedido(3, LocalDate.of(2025, 9, 22), 3, 30.0);  

        p1.finalizarPedido();
        p2.finalizarPedido();
        p3.finalizarPedido();

        System.out.printf("Total do Pedido 1: R$ %.2f\n", p1.getTotal());
        System.out.printf("Total do Pedido 2: R$ %.2f\n", p2.getTotal());
        System.out.printf("Total do Pedido 3: R$ %.2f\n", p3.getTotal());
    }
}

