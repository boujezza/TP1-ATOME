package net.thevpc.gaming.atom.examples.kombla.main.shared.dal;

import java.rmi.Remote;
import java.rmi.RemoteException;
import net.thevpc.gaming.atom.examples.kombla.main.shared.model.StartGameInfo;

public interface RMIServerService extends Remote {
    StartGameInfo connect(String playerName, RMIClientService clientService) throws RemoteException;

    void moveRight(int playerId) throws RemoteException;

    void moveLeft(int playerId) throws RemoteException;

    void moveUp(int playerId) throws RemoteException;

    void moveDown(int playerId) throws RemoteException;

    void releaseBomb(int playerId) throws RemoteException;
}
