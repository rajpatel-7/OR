import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class SJF {   
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter Size Of BT Array :::::::::: ");
        int n = sc.nextInt();
        int btArray[] = new int[n];
        System.out.println("Enter BT Time :::::: ");
        for(int i = 0 ; i < btArray.length ; i++)
        {
            System.out.print("Enter Process " + i + " BT : ");
            btArray[i] = sc.nextInt();
        }

        int finalctArray[] = findCTTime(btArray);
        calcCPUTime(finalctArray,btArray);
    }

    public static int[] findCTTime(int[] btArray)
    {
        int size = btArray.length;
        int array[] = new int[size];
    
        int temp;
        for(int i = 0 ; i < btArray.length - 1; i++)
        {
            for(int j = i+1; j < btArray.length ; j++)
            {
                if(btArray[i] > btArray[j])
                {
                    temp = btArray[i];
                    btArray[i] = btArray[j];
                    btArray[j] = temp;
                }
            }
        }

        
        int sum = 0;
        for(int i = 0 ; i < btArray.length; i++)
        {
            sum += btArray[i];
            array[i] = sum;
        }

        System.out.println();
         System.out.println("BT Array ::: ");
        for(int i = 0; i < btArray.length ; i++)
        {
            System.out.print(btArray[i] + ",");
        }
        System.out.println();
        System.out.println();

        System.out.println("CT Array ::: ");
        for(int i = 0; i < array.length ; i++)
        {
            System.out.print(array[i] + ",");
        }
        return array;

    }

    public static void calcCPUTime( int[] finalctArray, int[] btArray)
    {
        Scanner sc =new Scanner(System.in);
        int tatArray[] = new int[finalctArray.length];
        int atArray[] = new int[btArray.length];

        System.out.println();
        System.out.println();
        System.out.println("Enter Arrivals Time :::::: ");
        for(int i = 0 ; i < atArray.length ; i++)
        {
            System.out.print("Enter Process " + i + " Arrivals : ");
            atArray[i] = sc.nextInt();
        }

        int sumTat = 0;
        for(int i = 0 ; i < finalctArray.length ; i++)
        {
            tatArray[i] = finalctArray[i] - atArray[i];
            sumTat += tatArray[i];
        }
        int avgTat = sumTat / tatArray.length;
       



        System.out.println();
        System.out.println();
        System.out.println("TAT Array ::::::: ");
        for(int i = 0 ; i < finalctArray.length ; i++)
        {
            System.out.print(tatArray[i]  + ",");
        }
        System.out.println();
        System.out.print( "Avrage of TAT :::::::::::: " + avgTat);

        int wtArray[] = new int[tatArray.length];
        int sumWt = 0 ;

        for(int i = 0 ; i < tatArray.length ; i++)
        {
            wtArray[i] = tatArray[i] - btArray[i];
            sumWt += wtArray[i];
        }
        int avgWt = sumWt / wtArray.length;
        System.out.println();
        System.out.println();
        System.out.println("WT Array ::::::: ");
        for(int i = 0 ; i < wtArray.length ; i++)
        {
            
            System.out.print(wtArray[i]  + ",");
        }
        System.out.println();
        System.out.print( "Avrage of WT :::::::::::: " + avgWt);


    }
}
