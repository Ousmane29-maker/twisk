package twisk.simulation;

import twisk.monde.Etape;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class GestionnaireClients implements Iterable<Client> {
    private HashMap<Integer, Client> clients;

    public GestionnaireClients() {
        this.clients = new HashMap<>();
    }

    public void setClients(int... tabClients) {
        nettoyer(); // On vide d'abord pour éviter d'accumuler
        for (int numero : tabClients) {
            clients.put(numero, new Client(numero));
        }
    }

    public void allerA(int numeroClient, Etape etape, int rang) {
        Client client = getClient(numeroClient);
        if(client == null){
        }
        assert client != null : "Client numéro " + numeroClient + " introuvable";
        client.allerA(etape, rang);
    }

    public Client getClient(int numeroClient) {
        return clients.get(numeroClient); // Accès direct en O(1)
    }

    public int getNombreClients() {
        return clients.size();
    }

    @Override
    public Iterator<Client> iterator() {
        return clients.values().iterator();
    }

    public void nettoyer(){
        clients.clear();
    }

    public ArrayList<Client> getClients() {
        return new ArrayList<>(clients.values());
    }


}
