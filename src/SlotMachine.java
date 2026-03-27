import java.util.Random;

public class SlotMachine implements Iterator
{
    Random rng = new Random();
    private Coin[] coins;
    int size;

    public SlotMachine(int inputCoins)
    {
        coins = new Coin[inputCoins];
        for (int i = 0; i < inputCoins; i++)
        {
            coins[i] = new Coin();
        }
        size = inputCoins;
    }

    public Object next()
    {
        if (this.hasNext())
        {
            this.remove();
            System.out.println("Coin spent!");
        }
        else
        {
            System.out.println("No coins!");
        }
        return null;
    }

    public boolean hasNext()
    {
        return size > 0;
    }

    public void remove()
    {
        coins[size-1] = null;
        size--;
    }

    private void add()
    {
        if (size >= coins.length)
        {
            Coin[] temp = coins;
            coins = new Coin[size*2];
            for (int i = 0; i < size; i++)
            {
                coins[i] = temp[i];
            }
            coins[size] = new Coin();
        }
        else
        {
            coins[size] = new Coin();
        }
        size++;
    }

    public void pullSlotMachine()
    {
        this.next();
        if (rng.nextInt(5) == 0 && this.hasNext())
        {
            System.out.println("You won two coins.");
            this.add(); this.add();
        }
        else
        {
            System.out.println("No coins won.");
        }
    }

    public int pullUntilBroke()
    {
        int totalPulls = 0;
        while (this.hasNext())
        {
            pullSlotMachine();
            totalPulls++;
        }
        System.out.println("You have gone broke.");
        System.out.println("Total Pulls on Machine: " + totalPulls);
        return totalPulls;
    }
}
