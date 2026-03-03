public class Main 
{
    public static void main(String[] args)
    {
        int index = 0;
        Client linuxButton = new Client(createButton(index));
        index = 1;
        Client windowButton = new Client(createButton(index));

    }

    public static AbstractFactory createButton(int index)
    {
        if(index == 0)
        {
            return new LinuxFactory();
        }else if(index == 1)
        {
            return new WindowFactory();
        }
        return null;
    }
    
}
