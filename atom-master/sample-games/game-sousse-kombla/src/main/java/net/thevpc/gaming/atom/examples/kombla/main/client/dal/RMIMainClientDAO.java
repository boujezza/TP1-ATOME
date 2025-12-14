package net.thevpc.gaming.atom.examples.kombla.main.client.dal;

import net.thevpc.gaming.atom.examples.kombla.main.shared.dal.RMIServerService;
import net.thevpc.gaming.atom.examples.kombla.main.shared.engine.AppConfig;
import net.thevpc.gaming.atom.examples.kombla.main.shared.model.StartGameInfo;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIMainClientDAO implements MainClientDAO {

    private MainClientDAOListener listener;
    private AppConfig properties;
    private RMIServerService serverService;
    private RMIClientServiceImpl clientService;
    private int playerId;

    @Override
    public void start(MainClientDAOListener listener, AppConfig properties) {
        this.listener = listener;
        this.properties = properties;
    }

    @Override
    public StartGameInfo connect() {
        try {
            String serverAddress = properties.getServerAddress();
            int serverPort = properties.getServerPort();

            Registry registry = LocateRegistry.getRegistry(serverAddress, serverPort);
            serverService = (RMIServerService) registry.lookup("KomblaGame");

            clientService = new RMIClientServiceImpl();
            clientService.setListener(listener);

            StartGameInfo info = serverService.connect(properties.getPlayerName(), clientService);
            this.playerId = info.getPlayerId();
            return info;

        } catch (Exception e) {
            throw new RuntimeException("Failed to connect to RMI server", e);
        }
    }

    @Override
    public void sendMoveLeft() {
        try {
            if (serverService != null)
                serverService.moveLeft(playerId);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void sendMoveRight() {
        try {
            if (serverService != null)
                serverService.moveRight(playerId);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void sendMoveUp() {
        try {
            if (serverService != null)
                serverService.moveUp(playerId);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void sendMoveDown() {
        try {
            if (serverService != null)
                serverService.moveDown(playerId);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void sendFire() {
        try {
            if (serverService != null)
                serverService.releaseBomb(playerId);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
