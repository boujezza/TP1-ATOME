package net.thevpc.gaming.atom.examples.kombla.main.server.dal;

import net.thevpc.gaming.atom.examples.kombla.main.shared.dal.RMIClientService;
import net.thevpc.gaming.atom.examples.kombla.main.shared.dal.RMIServerService;
import net.thevpc.gaming.atom.examples.kombla.main.shared.model.StartGameInfo;
import net.thevpc.gaming.atom.examples.kombla.main.shared.model.DynamicGameModel;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class RMIServerServiceImpl extends UnicastRemoteObject implements RMIServerService {
    private MainServerDAOListener listener;
    private final Map<Integer, RMIClientService> clients = new ConcurrentHashMap<>();

    public RMIServerServiceImpl() throws RemoteException {
        super();
    }

    public void setListener(MainServerDAOListener listener) {
        this.listener = listener;
    }

    public void broadcast(DynamicGameModel model) {
        for (Map.Entry<Integer, RMIClientService> entry : clients.entrySet()) {
            try {
                entry.getValue().modelChanged(model);
            } catch (RemoteException e) {
                // Remove disconnected client
                clients.remove(entry.getKey());
                System.out.println("Client " + entry.getKey() + " disconnected.");
            }
        }
    }

    @Override
    public StartGameInfo connect(String playerName, RMIClientService clientService) throws RemoteException {
        if (listener == null) {
            throw new RemoteException("Server not ready");
        }
        StartGameInfo info = listener.onReceivePlayerJoined(playerName);
        clients.put(info.getPlayerId(), clientService);
        System.out.println("Client connected: " + playerName + " (ID: " + info.getPlayerId() + ")");
        return info;
    }

    @Override
    public void moveRight(int playerId) throws RemoteException {
        if (listener != null)
            listener.onReceiveMoveRight(playerId);
    }

    @Override
    public void moveLeft(int playerId) throws RemoteException {
        if (listener != null)
            listener.onReceiveMoveLeft(playerId);
    }

    @Override
    public void moveUp(int playerId) throws RemoteException {
        if (listener != null)
            listener.onReceiveMoveUp(playerId);
    }

    @Override
    public void moveDown(int playerId) throws RemoteException {
        if (listener != null)
            listener.onReceiveMoveDown(playerId);
    }

    @Override
    public void releaseBomb(int playerId) throws RemoteException {
        if (listener != null)
            listener.onReceiveReleaseBomb(playerId);
    }
}
