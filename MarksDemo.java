import java.util.Scanner;

class MarksOutOfBoundException extends Exception
{
    MarksOutOfBoundException(String message)
    {
        super(message);
    }
}

class MarksDemo
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks: ");
        int marks = sc.nextInt();

        try
        {
            if (marks > 100)
            {
                throw new MarksOutOfBoundException(
                    "Marks cannot be greater than 100."
                );
            }

            System.out.println("Marks: " + marks);
        }
        catch (MarksOutOfBoundException e)
        {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}