public class Singleton
{
    private static Singleton instance = null;

    private Singleton()
    {
        
    }

    public static Singleton getInstance()
    {
        if(instance == null)
        {
            System.out.println("Singleton instance is created");
            instance = new Singleton();
        }
        else
        {
            System.out.println("Is not possible create another singleton instance");
        }
        return instance;
    }
}