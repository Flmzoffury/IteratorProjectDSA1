public class Phone
{
    private int secretNumber = 6;

    private static Phone instance;

    private Phone()
    {
        if (secretNumber != 6)
        {
            secretNumber = 6;
        }
    }

    public int getSecretNumber()
    {
        return secretNumber;
    }

    public static Phone getInstance()
    {
        //Singleton design, I can only have one Phone exist
        if (instance == null)
        {
            instance = new Phone();
        }
        return instance;
    }

}
