public class Main 
{
    private static Facade facade;
    public static void main(String[] args)
    {
        facade = new Facade();
        facade.workOfOne();
        facade.workOfTwo();
        facade.workOfThree();
    }
}
