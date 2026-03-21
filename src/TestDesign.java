import java.util.Scanner;

public class TestDesign
{
    public static void main(String[] args)
    {
        /*
        System.out.println(Phone.getInstance().getSecretNumber());

        int[] list = new int[10];

        for (int i = 0; i < 10; i++)
        {
            list[i] = i*2+2;
        }


        for (int singleValue : list)
        {

        }
         */

        //Iterator - Slot Machine
        Scanner textInput = new Scanner(System.in);
        System.out.println("How many coins can you gamble with?");
        int coins = textInput.nextInt();
        SlotMachine mySlots = new SlotMachine(coins);
        mySlots.pullUntilBroke();
    }
}
