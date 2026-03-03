class Main
{
    public static void main(String[] args)
    {
        Vector vector = new Vector(5);
        IteratorVector it = vector.iterator();

        while(it.hasNext())
        {
            System.out.println(it.next());
        }

        it.reset();
        
    }
}
