class  IteratorVector 
{
    private int[] vectorDates;
    private int position;

    public IteratorVector(Vector vector)
    {
        vectorDates = vector.getDates();
        position = 0;
    }

    public boolean hasNext()
    {
        if(position < vectorDates.length)
        {
            return true;
        }

        return false;
    }

    public Object next()
    {
        int value = vectorDates[position];
        position++;
        return value;
    }

    public void reset()
    {
        position = 0;
    }
}
