class EvenThread extends Thread
{
    public void run()
    {
        for (int i = 2; i <= 20; i += 2)
        {
            System.out.println("Even: " + i);
        }
    }
}

class OddThread implements Runnable
{
    public void run()
    {
        for (int i = 1; i <= 20; i += 2)
        {
            System.out.println("Odd: " + i);
        }
    }
}

class TableThread extends Thread
{
    public synchronized void run()
    {
        for (int i = 1; i <= 10; i++)
        {
            System.out.println("5 x " + i + " = " + (5 * i));
        }
    }
}

public class ThreadDemo
{
    public static void main(String[] args)
    {
        EvenThread t1 = new EvenThread();

        OddThread obj = new OddThread();
        Thread t2 = new Thread(obj);

        TableThread t3 = new TableThread();

        t1.start();
        t2.start();
        t3.start();
    }
}