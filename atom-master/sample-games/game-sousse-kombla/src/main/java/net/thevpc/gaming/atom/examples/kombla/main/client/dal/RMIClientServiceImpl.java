package net.thevpc.gaming.atom.examples.kombla.main.client.dal;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

import net.thevpc.gaming.atom.examples.kombla.main.shared.dal.RMIClientService;
import net.thevpc.gaming.atom.examples.kombla.main.shared.model.DynamicGameModel;

public class RMIClientServiceImpl extends UnicastRemoteObject implements RMIClientService {
    private MainClientDAOListener listener;

    public RMIClientServiceImpl() throws RemoteException {
    }

    public void setListener(MainClientDAOListener listener) {
        this.listener = listener;
    }

    @Override
    public void modelChanged(DynamicGameModel model) {
        if (listener != null) {
            listener.onModelChanged(model);
        }
    }
}
