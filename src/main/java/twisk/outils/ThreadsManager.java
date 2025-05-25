package twisk.outils;

import javafx.concurrent.Task;
import java.util.ArrayList;
/**
 * Class threadManager, permet de gérer les thread.
 * Class Singleton.
 */
public class ThreadsManager {
    private final ArrayList<Thread> files;

    private static final ThreadsManager instance = new ThreadsManager();

    private ThreadsManager(){
        this.files=new ArrayList<>();
    }
    /**
     * GetInstance de la class ThreadsManager.
     * @return instance
     */
    public static ThreadsManager getInstance(){
        return instance;
    }
    /**
     * Appel de la fonction permet de démarrer les threads en utilisant start()
     * @param task type : Task.
     */
    public void lancer(Runnable task){
        Thread th = new Thread(task);
        this.files.add(th);
        th.start();
    }
    /**
     * Permet de détruire les threads stockés dans l'ArrayList de la class.
     */
    public void detruireTout(){
        for(Thread t : files){
            t.interrupt();
        }
        files.clear();
    }
}

