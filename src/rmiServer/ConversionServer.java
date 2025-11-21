package rmiServer;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

import rmiService.ConversionImpl;

public class ConversionServer {

    public static void main(String[] args) {
        try {
            // Start RMI registry on port 1099
            Registry registry = LocateRegistry.createRegistry(1099);
            System.out.println("RMI Registry started on port 1099...");

            // Create service instance
            ConversionImpl service = new ConversionImpl();

            // Publish service in registry
            registry.rebind("CONVERSION_SERVICE", service);
            System.out.println("Service registered and ready...");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
