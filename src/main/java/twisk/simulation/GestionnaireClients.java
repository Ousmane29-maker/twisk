package twisk.simulation;

import twisk.monde.Etape;

import java.util.ArrayList;
import java.util.Iterator;

public class GestionnaireClients implements Iterable<Client>{
    private ArrayList<Client> clients ;

    public GestionnaireClients(){
        this.clients = new ArrayList<>();
    }

    public void setClients(int... tabClients){
        for (int tabClient : tabClients) {
            clients.add(new Client(tabClient));
        }
    }

    public void allerA(int numeroClient, Etape etape, int rang){
        Client client = getClient(numeroClient);
        client.allerA(etape, rang);
    }

    public Client getClient(int numeroClient){
        Client client = null;
        boolean find =  false;
        Iterator<Client> it = iterator();
        while(it.hasNext() && !find){
            client = it.next();
            if (client.getNumeroClient() == numeroClient) {
                find = true;
            }
        }
        return client;
    }

    @Override
    public Iterator<Client> iterator() {
        return clients.iterator();
    }
}
