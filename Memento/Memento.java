public class Memento 
{
    private String state;
    public Memento(String state)
    {
        this.state = state;
    }    

    /**
     * Return the state of the memento
     * @return 
     */
    public String getEstate(){ return this.state; }

}
