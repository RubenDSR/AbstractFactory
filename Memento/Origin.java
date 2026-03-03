public class Origin
{
    private String state;

    /**
     * Sign a state to memento
     * @param state
     */
    public void setState(String state){ this.state = state; }

    /**
     * Create a new Memento
     * @return a Memento
     */
    public Memento createMemento(){ return new Memento(state); }

    /**
     * Setting a Memento
     * @param m The Memento to setting
     */
    public void setMemento(Memento m){ this.state = m.getEstate(); }

    /**
     * Return the memento state
     * @return
     */
    public String getState(){ return this.state; }
}