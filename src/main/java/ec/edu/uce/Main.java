package ec.edu.uce;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.ClienteService;
import ec.edu.uce.domain.model.Cliente;
import ec.edu.uce.domain.model.Pedido;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;


@QuarkusMain
public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

    
        @Inject
        ClienteService clienteService;

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Conectando a la base de datos Postgres...");
            
            
            Cliente c1 = new Cliente();
            c1.setNombre("Lorena");
            c1.setCedula("1002432323");
            c1.setPedidos(null);

            Pedido p1 = new Pedido();
            p1.setTotal(Double.valueOf(13.23));
            p1.setCliente(c1);
            p1.setFechaPedido(LocalDate.of(2026,3,4));

            Pedido p2 = new Pedido();
            p2.setTotal(Double.valueOf(13.23));
            p2.setCliente(c1);
            p2.setFechaPedido(LocalDate.of(2024,3,4));

            List<Pedido> pedido = new ArrayList<>();
            pedido.add(p1);
            pedido.add(p2);

            c1.setPedidos(pedido);

            this.clienteService.guardar(c1);
            
         
            return 0;
        }
    }
}