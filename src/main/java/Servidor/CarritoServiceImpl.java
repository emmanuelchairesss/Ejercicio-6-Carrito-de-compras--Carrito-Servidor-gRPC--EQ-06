/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servidor;

import grpc.carrito.*;
import io.grpc.stub.StreamObserver;
import java.util.ArrayList;
import java.util.List;

public class CarritoServiceImpl extends CarritoServiceGrpc.CarritoServiceImplBase {

    private List<Producto> inventario = new ArrayList<>();
    private List<Producto> carrito = new ArrayList<>();

    public CarritoServiceImpl() {

        inventario.add(
                Producto.newBuilder()
                        .setId(1)
                        .setNombre("Laptop")
                        .setCantidad(5)
                        .setPrecio(15000)
                        .build());

        inventario.add(
                Producto.newBuilder()
                        .setId(2)
                        .setNombre("Mouse")
                        .setCantidad(10)
                        .setPrecio(300)
                        .build());

        inventario.add(
                Producto.newBuilder()
                        .setId(3)
                        .setNombre("Teclado")
                        .setCantidad(7)
                        .setPrecio(700)
                        .build());
    }
    
    @Override
    public void listarProductos(Empty request,
            StreamObserver<ListaProductos> responseObserver) {
        ListaProductos.Builder lista = ListaProductos.newBuilder();
        
        for (Producto p : inventario) {
            Producto producto = Producto.newBuilder()
                    .setId(p.getId())
                    .setNombre(p.getNombre())
                    .setPrecio(p.getPrecio())
                    .setCantidad(0)
                    .build();

            lista.addProductos(producto);
        }
        responseObserver.onNext(lista.build());
        responseObserver.onCompleted();
    }

    @Override
    public void agregarProducto(ProductoRequest request,
            StreamObserver<Respuesta> responseObserver) {

        if (request.getCantidad() <= 0) {

            Respuesta r = Respuesta.newBuilder()
                    .setExito(false)
                    .setMensaje("Cantidad inválida")
                    .build();

            responseObserver.onNext(r);
            responseObserver.onCompleted();
            return;
        }
        for (Producto p : inventario) {
            if (p.getId() == request.getId()) {
                if (p.getPrecio() <= 0) {
                    Respuesta r = Respuesta.newBuilder()
                            .setExito(false)
                            .setMensaje("Precio inválido")
                            .build();
                    responseObserver.onNext(r);
                    responseObserver.onCompleted();
                    return;
                }

                Producto productoCarrito = Producto.newBuilder()
                        .setId(p.getId())
                        .setNombre(p.getNombre())
                        .setPrecio(p.getPrecio())
                        .setCantidad(request.getCantidad())
                        .build();
                carrito.add(productoCarrito);
                Respuesta r = Respuesta.newBuilder()
                        .setExito(true)
                        .setMensaje("Producto agregado")
                        .build();

                responseObserver.onNext(r);
                responseObserver.onCompleted();
                return;
            }
        }
        Respuesta r = Respuesta.newBuilder()
                .setExito(false)
                .setMensaje("Producto no encontrado")
                .build();
        responseObserver.onNext(r);
        responseObserver.onCompleted();
    }

    @Override
    public void verCarrito(Empty request,
            StreamObserver<ListaProductos> responseObserver) {
        ListaProductos lista = ListaProductos.newBuilder()
                .addAllProductos(carrito)
                .build();
        responseObserver.onNext(lista);
        responseObserver.onCompleted();
    }

    @Override
    public void comprar(Empty request,
            StreamObserver<Respuesta> responseObserver) {

        if (carrito.isEmpty()) {
            Respuesta r = Respuesta.newBuilder()
                    .setExito(false)
                    .setMensaje("Carrito vacío")
                    .build();
            responseObserver.onNext(r);
            responseObserver.onCompleted();
            return;
        }

        for (Producto p : carrito) {
            for (Producto inv : inventario) {
                if (inv.getId() == p.getId()) {
                    if (inv.getCantidad() < p.getCantidad()) {
                        Respuesta r = Respuesta.newBuilder()
                                .setExito(false)
                                .setMensaje("Inventario insuficiente")
                                .build();

                        responseObserver.onNext(r);
                        responseObserver.onCompleted();
                        return;
                    }
                }
            }
        }

        double subtotal = 0;
        System.out.println("====== FACTURA ======");
        for (Producto p : carrito) {
            double totalProducto = p.getPrecio() * p.getCantidad();
            subtotal += totalProducto;
            System.out.println(
                    p.getNombre()
                    + " x" + p.getCantidad()
                    + " $" + totalProducto
            );
            for (int i = 0; i < inventario.size(); i++) {
                Producto inv = inventario.get(i);
                if (inv.getId() == p.getId()) {
                    Producto actualizado = inv.toBuilder()
                            .setCantidad(inv.getCantidad() - p.getCantidad())
                            .build();

                    inventario.set(i, actualizado);
                }
            }
        }

        System.out.println("------------------------");
        int idTransaccion = (int) (Math.random() * 10000);

        double impuestos = subtotal * 0.16;
        double totalPagar = subtotal + impuestos;

        System.out.println("--- Factura Generada ---");
        System.out.println("ID Transacción: " + idTransaccion);
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("Impuestos (16%): $" + impuestos);
        System.out.println("TOTAL A PAGAR: $" + totalPagar);
        System.out.println("========================");
        carrito.clear();
        Respuesta r = Respuesta.newBuilder()
                .setExito(true)
                .setMensaje("Compra realizada")
                .build();

        responseObserver.onNext(r);
        responseObserver.onCompleted();
    }
}