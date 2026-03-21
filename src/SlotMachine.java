import java.util.Random;

public class SlotMachine implements Iterator
{
    Random rng = new Random();
    private int coins;

    public SlotMachine(int inputCoins)
    {
        coins = inputCoins;
    }

    public Object next()
    {
        coins--;
        System.out.println("Coin spent!");
        return null;
    }

    public boolean hasNext()
    {
        return coins > 0;
    }

    public void remove()
    {
        coins--;
    }

    public void pullSlotMachine()
    {
        this.next();
        if (rng.nextInt(5) == 0 && this.hasNext())
        {
            System.out.println("You won two coins.");
            coins += 2;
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
