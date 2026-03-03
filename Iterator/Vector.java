class Vector
{
    private int[] dates;
    public Vector(int size)
    {
        dates = new int[size];
        for(int i = 0; i < dates.length; i++)
            {
                dates[i] = i;
            }
    }

    public void setValues(int position, int value)
    {
        dates[position] = value;
    }

    public int getValue(int position)
    {
        return dates[position];
    }

    public int[] getDates()
    {
        return dates;
    }

    public IteratorVector iterator()
    {
        return new IteratorVector(this);
    }

    public int getDimension()
    {
        return dates.length;
    }
}