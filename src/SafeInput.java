import java.util.Scanner;

public class SafeInput
{
    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = "";
        do
        {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
        }while(retString.length() == 0);

        return retString;
    }

    public static int getInt(Scanner pipe, String prompt)
    {
        int retInt = 0;
        boolean finish = false;
        do
        {
            System.out.print("\n" + prompt + ": ");

            if(pipe.hasNextInt())
            {
                retInt = pipe.nextInt();
                pipe.nextLine();
                finish = true;
            }
            else
            {
                String trash = pipe.nextLine();
                System.out.println("You said your integer is: " + trash);
                System.out.println("That is not a valid integer.");
            }

        } while(!finish);

        return retInt;
    }

    public static double getDouble(Scanner pipe, String prompt)
    {
        double retDouble = 0;
        boolean done = false;
        do
        {
            System.out.print("\n" + prompt + ": ");
            if(pipe.hasNextDouble())
            {
                retDouble = pipe.nextDouble();
                pipe.nextLine();
                done = true;
            }
            else
            {
                String trash = pipe.nextLine();
                System.out.println("You said your number is: " + trash);
                System.out.println("That is not a valid double.");
            }

        } while(!done);

        return retDouble;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int retInt = 0;
        boolean done = false;
        do
        {
            System.out.print("\n" + prompt + " [" + low + "-" + high + "]: ");
            if(pipe.hasNextInt())
            {
                retInt = pipe.nextInt();
                pipe.nextLine();

                if(retInt >= low && retInt <= high)
                {
                    done = true;
                }
                else
                {
                    System.out.println("Number must be between " + low + " and " + high);
                }
            }
            else
            {
                String trash = pipe.nextLine();
                System.out.println("You said: " + trash);
                System.out.println("That is not a valid integer.");
            }

        }while(!done);

        return retInt;
    }

    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double retDouble = 0;
        boolean done = false;
        do
        {
            System.out.print("\n" + prompt + " [" + low + "-" + high + "]: ");
            if(pipe.hasNextDouble())
            {
                retDouble = pipe.nextDouble();
                pipe.nextLine();

                if(retDouble >= low && retDouble <= high)
                {
                    done = true;
                }
                else
                {
                    System.out.println("Number must be between " + low + " and " + high);
                }
            }
            else
            {
                String trash = pipe.nextLine();
                System.out.println("You said: " + trash);
                System.out.println("That is not a valid double.");
            }

        } while(!done);

        return retDouble;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        String response;

        do
        {
            System.out.print("\n" + prompt + " [Y/N]: ");
            response = pipe.nextLine();

            if(response.equalsIgnoreCase("Y"))
            {
                return true;
            }
            else if(response.equalsIgnoreCase("N"))
            {
                return false;
            }
            else
            {
                System.out.println("Please enter Y or N.");
            }

        } while(true);
    }

    public static String getRegExString(Scanner pipe, String prompt, String regEx)
    {
        String response = "";
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + ": ");
            response = pipe.nextLine();

            if(response.matches(regEx))
            {
                done = true;
            }
            else
            {
                System.out.println("Input does not match the required format.");
            }

        } while(!done);

        return response;
    }
}


