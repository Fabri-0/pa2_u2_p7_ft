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

        // ================= CLIENTE - NATIVE QUERY ================
        Optional<Cliente> clienteEncontrado = this.clienteService.buscarPorEmailNative("fabricio@gmail.com");
        if (clienteEncontrado.isPresent()) {
            System.out.println("Cliente encontrado: " + clienteEncontrado.get());
        } else {
            System.out.println("Cliente no encontrado");
        }

        List<Cliente> clientes = this.clienteService.listarTodoNative();
        clientes.forEach(System.out::println);

        // ================= DETALLE PEDIDO - NATIVE QUERY ================
        Optional<DetallePedido> detalleEncontrado = this.detallePedidoService.buscarPorCantidadNative(5);
        if (detalleEncontrado.isPresent()) {
            System.out.println("DetallePedido encontrado: " + detalleEncontrado.get());
        } else {
            System.out.println("DetallePedido no encontrado");
        }

        List<DetallePedido> detalles = this.detallePedidoService.listarTodoNative();
        detalles.forEach(System.out::println);

        // ================= PRODUCTO - NATIVE QUERY ================
        Optional<Producto> productoEncontrado = this.productoService.buscarPorNombreNative("Play Station 5 PRO");
        if (productoEncontrado.isPresent()) {
            System.out.println("Producto encontrado: " + productoEncontrado.get());
        } else {
            System.out.println("Producto no encontrado");
        }

        List<Producto> productos = this.productoService.listarTodoNative();
        productos.forEach(System.out::println);

        // ================= PAGO - NATIVE QUERY ================
        Optional<Pago> pagoEncontrado = this.pagoService.buscarPorEstadoNative("Completado");
        if (pagoEncontrado.isPresent()) {
            System.out.println("Pago encontrado: " + pagoEncontrado.get());
        } else {
            System.out.println("Pago no encontrado");
        }

        List<Pago> pagos = this.pagoService.listarTodoNative();
        pagos.forEach(System.out::println);

        // ================= ENVIO - NATIVE QUERY ================
        Optional<Envio> envioEncontrado = this.envioService.buscarPorNumeroGuiaNative("GUIA-12345");
        if (envioEncontrado.isPresent()) {
            System.out.println("Envio encontrado: " + envioEncontrado.get());
        } else {
            System.out.println("Envio no encontrado");
        }

        List<Envio> envios = this.envioService.listarTodoNative();
        envios.forEach(System.out::println);

        return 0;
    }

}
