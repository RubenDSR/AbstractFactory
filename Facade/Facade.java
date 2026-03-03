public class Facade
{
    private ClassOne classOne;
    private ClassTwo classTwo;
    private ClassThree classThree;

    public Facade()
    {
        this.classOne = new ClassOne();
        this.classTwo = new ClassTwo();
        this.classThree = new ClassThree();
    }

    public void workOfOne(){ this.classOne.workOfOne(); }

    public void workOfTwo(){ this.classTwo.workOfTwo(); }

    public void workOfThree(){ this.classThree.workOfThree(); }
    
}