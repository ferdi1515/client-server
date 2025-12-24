/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.echo.clientserver.sayhello;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface SayHello extends Remote {
    String sayHello(String name) throws RemoteException;
}
