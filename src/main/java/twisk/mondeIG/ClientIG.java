
package twisk.mondeIG;

public class ClientIG {
    private EtapeIG etapeIG;
    private int noClient;
    private int rangClient;

    public ClientIG (EtapeIG etapeIG, int noClient, int rangClient){
        this.etapeIG = etapeIG;
        this.noClient = noClient;
        this.rangClient = rangClient;
    }

    public int getNoClient() {
        return noClient;
    }

    public void setNoClient(int noClient) {
        this.noClient = noClient;
    }

    public int getRangClient() {
        return rangClient;
    }

    public void setRangClient(int rangClient) {
        this.rangClient = rangClient;
    }

    public EtapeIG getEtapeIG() {
        return etapeIG;
    }

    public void setEtapeIG(EtapeIG etapeIG) {
        this.etapeIG = etapeIG;
    }

    @Override
    public String toString() {
        return "ClientIG{" +
                "etapeIG=" + etapeIG +
                ", noClient=" + noClient +
                ", rangClient=" + rangClient +
                '}';
    }
}
