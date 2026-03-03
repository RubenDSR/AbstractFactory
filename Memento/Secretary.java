import java.util.ArrayList;

public class Secretary
{

    private ArrayList<Memento> mementos = new ArrayList<Memento>();

    public void addMemento(Memento m){ this.mementos.add(m); }
    public Memento getMemento(int i){ return this.mementos.get(i); }


}