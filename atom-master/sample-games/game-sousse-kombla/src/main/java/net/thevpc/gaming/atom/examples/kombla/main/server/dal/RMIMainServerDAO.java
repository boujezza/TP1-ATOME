package net.thevpc.gaming.atom.examples.kombla.main.server.dal;

import net.thevpc.gaming.atom.examples.kombla.main.shared.engine.AppConfig;
import net.thevpc.gaming.atom.examples.kombla.main.shared.model.DynamicGameModel;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIMainServerDAO implements MainServerDAO {
    private RMIServerServiceImpl serverService;

    @Override
    public void start(MainServerDAOListener listener, AppConfig properties) {
        try {
            serverService = new RMIServerServiceImpl();
            serverService.setListener(listener);
            int port = properties.getServerPort();
            Registry registry;
            try {
                registry = LocateRegistry.createRegistry(port);
                System.out.println("RMI Registry created on port " + port);
            } catch (Exception e) {
                registry = LocateRegistry.getRegistry(port);
                System.out.println("RMI Registry found on port " + port);
            }

            registry.rebind("KomblaGame", serverService);
            System.out.println("RMIServerService bound in registry");

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to start RMI server", e);
        }
    }

    @Override
    public void sendModelChanged(DynamicGameModel model) {

        if (serverService != null) {
            serverService.broadcast(model);
        }
    }
}
