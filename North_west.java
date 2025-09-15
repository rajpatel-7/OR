import java.util.Scanner;

public class North_west {
        int supply[] = new int[3];
        int demand[] = new int[4];
        int array[][] = new int[3][4];
        int finalArray[][] = new int[3][4];
        public static void main(String[] args)
        {
            North_west nc = new North_west();
            nc.getInput();
            nc.solveProblem();
        }   

       

        public void solveProblem()
{
    int totalCost = 0;

    for(int i = 0; i < 3 ; i++)
    {
        for(int j = 0; j < 4; j++)
        {
            if(supply[i] == 0)
                break;

            if(demand[j] == 0)
                continue;

            if(demand[j] < supply[i])
            {
                supply[i] -= demand[j];
                finalArray[i][j] = demand[j];
                totalCost += demand[j] * array[i][j];
                demand[j] = 0;
            }
            else
            {
                demand[j] -= supply[i];
                finalArray[i][j] = supply[i];
                totalCost += supply[i] * array[i][j];
                supply[i] = 0;
            }
        }
    }

    System.out.println("\nOur Final Allocation Matrix : ");
    for(int i = 0 ; i < 3 ; i++)
    {
        for(int j = 0; j < 4 ; j++)
        {
            System.out.print(finalArray[i][j] + "\t");
        }
        System.out.println();
    }

    System.out.println("\nTotal Transportation Cost = " + totalCost);
}


    public void getInput()
    {
        Scanner sc = new Scanner(System.in);
        for(int d = 0 ; d < 4 ; d++ )
        {
            System.out.print("Enter Demand of WorkHouse " + d + " :: ");
            demand[d] = sc.nextInt(); 
        }

        for(int s = 0 ; s < 3 ; s++ )
        {
            System.out.print("Enter supply of Factory " + s + " :: ");
            supply[s] = sc.nextInt(); 
        }

        for(int i = 0 ; i < 3 ; i++)
        {
            for(int j = 0; j < 4 ; j++)
            {
                System.out.print("Enter Element in That Index " + i + "," + j  +" ::::  ");
                array[i][j] = sc.nextInt();
            }
        }

        for(int i = 0 ; i < 3 ; i++)
        {
            for(int j = 0; j < 4 ; j++)
            {
                System.out.print(array[i][j]);
                System.out.print("  ");
            }
            System.out.println("");
        }

        System.out.print("Supply of Factory : ");
        for(int s = 0 ; s < 3 ; s++ )
        {
            System.out.print(supply[s] + " ");
        }

        System.out.println("");
        System.out.print("demand of WorkHouse : ");
        for(int d = 0 ; d < 4 ; d++ )
        {
            System.out.print(demand[d] + " ");
        }
    }
    
}
