public class Main 
{
    public static void main(String[] args)
    {
        Secretary secretary = new Secretary();
        Origin origin = new Origin();
        origin.setState("State 1");
        origin.setState("State 2");
        secretary.addMemento(origin.createMemento());
        origin.setState("State 3");
        secretary.addMemento(origin.createMemento());
        origin.setState("State 4");
        secretary.addMemento(origin.createMemento());
        origin.setMemento(secretary.getMemento(1));
        System.out.println(origin.getState());
    }
    
}
