package ec.edu.uce.pa.grupo.u2;

import java.time.LocalDateTime;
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

        // ================= CLIENTE - NAMED QUERY ================
        Optional<Cliente> clienteNamed1 = this.clienteService.buscarPorEmailNamed("fabricio@gmail.com");
        if (clienteNamed1.isPresent()) {
            System.out.println("Cliente encontrado: " + clienteNamed1.get());
        } else {
            System.out.println("Cliente no encontrado");
        }

        Optional<Cliente> clienteNamed2 = this.clienteService.buscarPorApellidoNamed("Paucar");
        if (clienteNamed2.isPresent()) {
            System.out.println("Cliente encontrado: " + clienteNamed2.get());
        } else {
            System.out.println("Cliente no encontrado");
        }

        // ================= DETALLE PEDIDO - NAMED QUERY ================
        Optional<DetallePedido> detalleNamed1 = this.detallePedidoService.buscarPorCantidadNamed(5);
        if (detalleNamed1.isPresent()) {
            System.out.println("DetallePedido encontrado: " + detalleNamed1.get());
        } else {
            System.out.println("DetallePedido no encontrado");
        }

        Optional<DetallePedido> detalleNamed2 = this.detallePedidoService.buscarPorPrecioUnitarioNamed(12.50);
        if (detalleNamed2.isPresent()) {
            System.out.println("DetallePedido encontrado: " + detalleNamed2.get());
        } else {
            System.out.println("DetallePedido no encontrado");
        }

        // ================= PRODUCTO - NAMED QUERY ================
        Optional<Producto> productoNamed1 = this.productoService.buscarPorNombreNamed("Play Station 5 PRO");
        if (productoNamed1.isPresent()) {
            System.out.println("Producto encontrado: " + productoNamed1.get());
        } else {
            System.out.println("Producto no encontrado");
        }

        Optional<Producto> productoNamed2 = this.productoService.buscarPorStockNamed(10);
        if (productoNamed2.isPresent()) {
            System.out.println("Producto encontrado: " + productoNamed2.get());
        } else {
            System.out.println("Producto no encontrado");
        }

        // ================= PAGO - NAMED QUERY ================
        Optional<Pago> pagoNamed1 = this.pagoService.buscarPorEstadoNamed("Completado");
        if (pagoNamed1.isPresent()) {
            System.out.println("Pago encontrado: " + pagoNamed1.get());
        } else {
            System.out.println("Pago no encontrado");
        }

        Optional<Pago> pagoNamed2 = this.pagoService.buscarPorMetodoPagoNamed("Tarjeta de Crédito");
        if (pagoNamed2.isPresent()) {
            System.out.println("Pago encontrado: " + pagoNamed2.get());
        } else {
            System.out.println("Pago no encontrado");
        }

        // ================= ENVIO - NAMED QUERY ================
        Optional<Envio> envioNamed1 = this.envioService.buscarPorNumeroGuiaNamed("GUIA-12345");
        if (envioNamed1.isPresent()) {
            System.out.println("Envio encontrado: " + envioNamed1.get());
        } else {
            System.out.println("Envio no encontrado");
        }

        Optional<Envio> envioNamed2 = this.envioService.buscarPorCiudadNamed("Quito");
        if (envioNamed2.isPresent()) {
            System.out.println("Envio encontrado: " + envioNamed2.get());
        } else {
            System.out.println("Envio no encontrado");
        }

        return 0;
    }

}
