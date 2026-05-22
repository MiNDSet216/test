import java.util.ArrayList;
import java.util.List;

public class Model {
    private int value;
    private List<Observer> observers = new ArrayList<>();

    public int getValue(){return value;}
    public void addObserver(Observer o){
        observers.add(o);
    }
    public void setValue(int v){
        value = v;
        notifyObservers(v);
    }

    public void notifyObservers(int value){
        for (Observer obs: observers){
            obs.update(value);
        }
    }
}
