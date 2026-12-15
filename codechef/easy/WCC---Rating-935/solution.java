import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main(String[] args) throws java.lang.Exception
    {
        // your code goes here
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        int i = 1;
        while (i <= T)
        {
            int X = sc.nextInt();
            String total_points = sc.next();

            int Carlsen_points = 0;
            int Chef_points = 0;

            for (int j = 0; j <= total_points.length() - 1; j++)
            {
                char ch = total_points.charAt(j);
                if (ch == 'C')
                {
                    Carlsen_points += 2;
                }
                else if (ch == 'N')
                {
                    Chef_points += 2;
                }
                else if (ch == 'D')
                {
                    Carlsen_points += 1;
                    Chef_points += 1;
                }
            }

            int Carlsen_prize = 0;
            if (Chef_points > Carlsen_points)
            {
                Carlsen_prize = 40 * X;
            }
            else if (Chef_points == Carlsen_points)
            {
                Carlsen_prize = 55 * X;
            }
            else {
                Carlsen_prize = 60 * X;
            }
            System.out.println(Carlsen_prize);
            i++;
        }

    }
}