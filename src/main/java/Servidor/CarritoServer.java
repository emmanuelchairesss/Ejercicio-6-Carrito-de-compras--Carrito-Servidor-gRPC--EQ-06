/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Servidor;

import io.grpc.Server;
import io.grpc.ServerBuilder;
/**
 *
 * @author Carlos
 */
public class CarritoServer {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception {

        Server server = ServerBuilder
                .forPort(50052)
                .addService(new CarritoServiceImpl())
                .build();
        server.start();
        System.out.println("Servidor iniciado");
        server.awaitTermination();
    }
    
}
