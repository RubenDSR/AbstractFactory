public class Client 
{
    public Client(AbstractFactory button)
    {
        Buttom b = button.createButton();
        b.paintButtom();
    }   
}
