package ec.edu.uce.pa.grupo.u2;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.application.ClienteService;
import ec.edu.uce.pa.grupo.u2.pedido.application.DetallePedidoService;
import ec.edu.uce.pa.grupo.u2.pedido.application.EnvioService;
import ec.edu.uce.pa.grupo.u2.pedido.application.PagoService;
import ec.edu.uce.pa.grupo.u2.pedido.application.PedidoService;
import ec.edu.uce.pa.grupo.u2.pedido.application.ProductoService;
import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Cliente;
import ec.edu.uce.pa.grupo.u2.pedido.domain.model.DetallePedido;
import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Envio;
import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Pago;
import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Producto;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PedidoService pedidoService;

    @Inject
    private DetallePedidoService detallePedidoService;

    @Inject
    private EnvioService envioService;

    @Inject
    private PagoService pagoService;

    @Inject
    private ProductoService productoService;

    @Inject
    private ClienteService clienteService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        /*
        Pedido pedido1 = new Pedido();
        pedido1.setNumero("PED-001");
        pedido1.setProducto("Laptop");
        pedido1.setPrecio(850.00);
        pedido1.setFecha(LocalDateTime.now());
        this.pedidoService.guardar(pedido1);

        Pedido pedido2 = new Pedido();
        pedido2.setNumero("PED-002");
        pedido2.setProducto("telefono");
        pedido2.setPrecio(100.00);
        pedido2.setFecha(LocalDateTime.now());
        this.pedidoService.guardar(pedido2);

        Cliente cliente1 = new Cliente();
        cliente1.setNombre("Fabricio");
        cliente1.setApellido("Topon");
        cliente1.setEmail("fabricio@gmail.com");
        cliente1.setTelefono("0987654999");
        this.clienteService.guardar(cliente1);

        Cliente cliente2 = new Cliente();
        cliente2.setNombre("Emily");
        cliente2.setApellido("Paucar");
        cliente2.setEmail("emily@gmail.com");
        cliente2.setTelefono("0994128756");
        this.clienteService.guardar(cliente2);

        Cliente cliente3 = new Cliente();
        cliente3.setNombre("Hugo");
        cliente3.setApellido("Topon");
        cliente3.setEmail("hugo@gmail.com");
        cliente3.setTelefono("0983412098");
        this.clienteService.guardar(cliente3);

        DetallePedido detallePedido = new DetallePedido();
        detallePedido.setCantidad(5);
        detallePedido.setPrecioUnitario(12.50);
        detallePedido.setDescuento(2.50);
        detallePedido.setSubtotal(60.00);
        this.detallePedidoService.guardar(detallePedido);

        Producto producto = new Producto();
        producto.setNombre("Play Station 5 PRO");
        producto.setDescripcion("Play Station 5 PRO - 512GB SSD");
        producto.setPrecio(1200.0);
        producto.setStock(10);
        this.productoService.guardar(producto);

        Pago pago = new Pago();
        pago.setMonto(150.75);
        pago.setMetodoPago("Tarjeta de Crédito");
        pago.setFechaPago(LocalDateTime.now());
        pago.setEstado("Completado");
        this.pagoService.guardar(pago);

        Envio envio = new Envio();
        envio.setDireccion("Av. Amazonas y Naciones Unidas");
        envio.setCiudad("Quito");
        envio.setCodigoPostal("170507");
        envio.setNumeroGuia("GUIA-12345");
        this.envioService.guardar(envio);
        */

        // ================= PEDIDO - CRITERIA ================
        Optional<Pedido> pedidoCriteria = this.pedidoService.buscarPorNumeroCriteria("PED-001");
        if (pedidoCriteria.isPresent()) {
            System.out.println("Pedido encontrado (Criteria): " + pedidoCriteria.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        List<Pedido> pedidosFiltroCompleto = this.pedidoService.buscarTodoCriteria("PED-002", "telefono", 100.00);
        pedidosFiltroCompleto.forEach(System.out::println);

        List<Pedido> pedidosUnaCondicion = this.pedidoService.buscarTodoCriteria("PED-002", null, null);
        pedidosUnaCondicion.forEach(System.out::println);

        List<Pedido> pedidosDosCondiciones = this.pedidoService.buscarTodoCriteria("PED-002", "telefono", null);
        pedidosDosCondiciones.forEach(System.out::println);

        List<Pedido> pedidosSinFiltro = this.pedidoService.buscarTodoCriteria(null, null, null);
        pedidosSinFiltro.forEach(System.out::println);

        // ================= CLIENTE - CRITERIA ================
        Optional<Cliente> clienteCriteria = this.clienteService.buscarPorEmailCriteria("fabricio@gmail.com");
        if (clienteCriteria.isPresent()) {
            System.out.println("Cliente encontrado (Criteria): " + clienteCriteria.get());
        } else {
            System.out.println("Cliente no encontrado");
        }

        List<Cliente> clientesFiltroCompleto = this.clienteService.buscarTodoCriteria("Fabricio", "Topon",
                "fabricio@gmail.com");
        clientesFiltroCompleto.forEach(System.out::println);

        List<Cliente> clientesUnaCondicion = this.clienteService.buscarTodoCriteria(null, "Topon", null);
        clientesUnaCondicion.forEach(System.out::println);

        List<Cliente> clientesDosCondiciones = this.clienteService.buscarTodoCriteria("Fabricio", "Topon", null);
        clientesDosCondiciones.forEach(System.out::println);

        List<Cliente> clientesSinFiltro = this.clienteService.buscarTodoCriteria(null, null, null);
        clientesSinFiltro.forEach(System.out::println);

        // ================= DETALLE PEDIDO - CRITERIA ================
        Optional<DetallePedido> detalleCriteria = this.detallePedidoService.buscarPorCantidadCriteria(5);
        if (detalleCriteria.isPresent()) {
            System.out.println("DetallePedido encontrado (Criteria): " + detalleCriteria.get());
        } else {
            System.out.println("DetallePedido no encontrado");
        }

        List<DetallePedido> detallesFiltroCompleto = this.detallePedidoService.buscarTodoCriteria(5, 10.00, 2.00);
        detallesFiltroCompleto.forEach(System.out::println);

        List<DetallePedido> detallesUnaCondicion = this.detallePedidoService.buscarTodoCriteria(5, null, null);
        detallesUnaCondicion.forEach(System.out::println);

        List<DetallePedido> detallesDosCondiciones = this.detallePedidoService.buscarTodoCriteria(5, 10.00, null);
        detallesDosCondiciones.forEach(System.out::println);

        List<DetallePedido> detallesSinFiltro = this.detallePedidoService.buscarTodoCriteria(null, null, null);
        detallesSinFiltro.forEach(System.out::println);

        // ================= PRODUCTO - CRITERIA ================
        Optional<Producto> productoCriteria = this.productoService.buscarPorNombreCriteria("Play Station 5 PRO");
        if (productoCriteria.isPresent()) {
            System.out.println("Producto encontrado (Criteria): " + productoCriteria.get());
        } else {
            System.out.println("Producto no encontrado");
        }

        List<Producto> productosFiltroCompleto = this.productoService.buscarTodoCriteria("Play Station", 1000.0, 5);
        productosFiltroCompleto.forEach(System.out::println);

        List<Producto> productosUnaCondicion = this.productoService.buscarTodoCriteria("Play", null, null);
        productosUnaCondicion.forEach(System.out::println);

        List<Producto> productosDosCondiciones = this.productoService.buscarTodoCriteria("Play", 1000.0, null);
        productosDosCondiciones.forEach(System.out::println);

        List<Producto> productosSinFiltro = this.productoService.buscarTodoCriteria(null, null, null);
        productosSinFiltro.forEach(System.out::println);

        // ================= PAGO - CRITERIA ================
        Optional<Pago> pagoCriteria = this.pagoService.buscarPorEstadoCriteria("Completado");
        if (pagoCriteria.isPresent()) {
            System.out.println("Pago encontrado (Criteria): " + pagoCriteria.get());
        } else {
            System.out.println("Pago no encontrado");
        }

        List<Pago> pagosFiltroCompleto = this.pagoService.buscarTodoCriteria("Completado", "Tarjeta", 100.0);
        pagosFiltroCompleto.forEach(System.out::println);

        List<Pago> pagosUnaCondicion = this.pagoService.buscarTodoCriteria("Completado", null, null);
        pagosUnaCondicion.forEach(System.out::println);

        List<Pago> pagosDosCondiciones = this.pagoService.buscarTodoCriteria("Completado", "Tarjeta", null);
        pagosDosCondiciones.forEach(System.out::println);

        List<Pago> pagosSinFiltro = this.pagoService.buscarTodoCriteria(null, null, null);
        pagosSinFiltro.forEach(System.out::println);

        // ================= ENVIO - CRITERIA ================
        Optional<Envio> envioCriteria = this.envioService.buscarPorNumeroGuiaCriteria("GUIA-12345");
        if (envioCriteria.isPresent()) {
            System.out.println("Envio encontrado (Criteria): " + envioCriteria.get());
        } else {
            System.out.println("Envio no encontrado");
        }

        List<Envio> enviosFiltroCompleto = this.envioService.buscarTodoCriteria("GUIA-12345", "Quito", "Amazonas");
        enviosFiltroCompleto.forEach(System.out::println);

        List<Envio> enviosUnaCondicion = this.envioService.buscarTodoCriteria(null, "Quito", null);
        enviosUnaCondicion.forEach(System.out::println);

        List<Envio> enviosDosCondiciones = this.envioService.buscarTodoCriteria("GUIA-12345", "Quito", null);
        enviosDosCondiciones.forEach(System.out::println);

        List<Envio> enviosSinFiltro = this.envioService.buscarTodoCriteria(null, null, null);
        enviosSinFiltro.forEach(System.out::println);

        return 0;
    }

}
