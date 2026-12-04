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

        // ================= CLIENTE - NAMED NATIVE QUERY ================
        Optional<Cliente> clienteNamedNative1 = this.clienteService.buscarPorEmailNamedNative("fabricio@gmail.com");
        if (clienteNamedNative1.isPresent()) {
            System.out.println("Cliente encontrado: " + clienteNamedNative1.get());
        } else {
            System.out.println("Cliente no encontrado");
        }

        Optional<Cliente> clienteNamedNative2 = this.clienteService.buscarPorApellidoNamedNative("Paucar");
        if (clienteNamedNative2.isPresent()) {
            System.out.println("Cliente encontrado: " + clienteNamedNative2.get());
        } else {
            System.out.println("Cliente no encontrado");
        }

        // ================= DETALLE PEDIDO - NAMED NATIVE QUERY ================
        Optional<DetallePedido> detalleNamedNative1 = this.detallePedidoService.buscarPorCantidadNamedNative(5);
        if (detalleNamedNative1.isPresent()) {
            System.out.println("DetallePedido encontrado: " + detalleNamedNative1.get());
        } else {
            System.out.println("DetallePedido no encontrado");
        }

        Optional<DetallePedido> detalleNamedNative2 = this.detallePedidoService
                .buscarPorPrecioUnitarioNamedNative(12.50);
        if (detalleNamedNative2.isPresent()) {
            System.out.println("DetallePedido encontrado: " + detalleNamedNative2.get());
        } else {
            System.out.println("DetallePedido no encontrado");
        }

        // ================= PRODUCTO - NAMED NATIVE QUERY ================
        Optional<Producto> productoNamedNative1 = this.productoService
                .buscarPorNombreNamedNative("Play Station 5 PRO");
        if (productoNamedNative1.isPresent()) {
            System.out.println("Producto encontrado: " + productoNamedNative1.get());
        } else {
            System.out.println("Producto no encontrado");
        }

        Optional<Producto> productoNamedNative2 = this.productoService.buscarPorStockNamedNative(10);
        if (productoNamedNative2.isPresent()) {
            System.out.println("Producto encontrado: " + productoNamedNative2.get());
        } else {
            System.out.println("Producto no encontrado");
        }

        // ================= PAGO - NAMED NATIVE QUERY ================
        Optional<Pago> pagoNamedNative1 = this.pagoService.buscarPorEstadoNamedNative("Completado");
        if (pagoNamedNative1.isPresent()) {
            System.out.println("Pago encontrado: " + pagoNamedNative1.get());
        } else {
            System.out.println("Pago no encontrado");
        }

        Optional<Pago> pagoNamedNative2 = this.pagoService.buscarPorMetodoPagoNamedNative("Tarjeta de Crédito");
        if (pagoNamedNative2.isPresent()) {
            System.out.println("Pago encontrado: " + pagoNamedNative2.get());
        } else {
            System.out.println("Pago no encontrado");
        }

        // ================= ENVIO - NAMED NATIVE QUERY ================
        Optional<Envio> envioNamedNative1 = this.envioService.buscarPorNumeroGuiaNamedNative("GUIA-12345");
        if (envioNamedNative1.isPresent()) {
            System.out.println("Envio encontrado: " + envioNamedNative1.get());
        } else {
            System.out.println("Envio no encontrado");
        }

        Optional<Envio> envioNamedNative2 = this.envioService.buscarPorCiudadNamedNative("Quito");
        if (envioNamedNative2.isPresent()) {
            System.out.println("Envio encontrado: " + envioNamedNative2.get());
        } else {
            System.out.println("Envio no encontrado");
        }

        return 0;
    }

}
