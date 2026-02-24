class Task3
{
    static int countEvenDigits(int n)
    {
        int count = 0;

        while(n > 0)
        {
            int digit = n % 10;  

            if(digit % 2 == 0)   
            {
                count++;
            }

            n = n / 10;         
        }

        return count;
    }

    public static void main(String[] args)
    {
        int number = 123456;
        int result = countEvenDigits(number);

        System.out.println("Even digits count is " + result);
    }
} 