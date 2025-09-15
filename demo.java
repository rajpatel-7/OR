import java.util.Scanner;

public class demo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int z
            ,temp
            ,max = 0,
            n = 0;
        for(int x1 = 0 ; x1 < 5 ; x1++)
        {
            for(int x2 = 0 ; x2 < 5 ; x2++)
            {
               
                if (x1 + x2 <= 4) {
                    temp = 3 * x1 + 2 * x2;
                    System.out.println("x1 : " + x1);
                    System.out.println("x2 : " + x2);
                    System.out.println("temp : " + temp);

                    System.out.println();
                    System.out.println();
                    System.out.println();
                    if(temp > max)
                    {
                        max = temp;
                    }
                }
            }
        }
        System.out.println("max : " + max);
    }
}

