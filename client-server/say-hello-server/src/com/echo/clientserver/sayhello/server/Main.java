package com.echo.clientserver.sayhello.server;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Main {
    public static void main(String[] args) throws RemoteException {
        Registry registry = LocateRegistry.createRegistry(1099);
        SayHelloServer sayHello = new SayHelloServer();
        registry.rebind("sayHello", sayHello);
        System.out.println("Server Telah Berjalan di Port 1099...");
    }
}
