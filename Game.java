import java.util.Scanner;

public class Game {
    public static void main(String[] args) {
        int[][] userMatrix = staticMatrix();
        displayMatrix(userMatrix);
        find_seddal_point(userMatrix);
        
    }

    public static int[][] staticMatrix()
    {
        int matrix[][] = {
            {-2,3,2,},
            {3,5,4,},
            {2,3,4,}
        };
        return matrix;
    }

    public static void find_seddal_point(int[][] userMatrix)
    {

        int maxMin = findRowMin(userMatrix);
        int minMax = findColMax(userMatrix);

        if(maxMin == minMax)
        {
            System.out.print("Yehhh , Your Game Saddel Point Is ::::::  "  + maxMin);
        }
        else
        {
            System.out.println("Ohhhhh! , No Saddel Point In This Game ::::::::::: ");
        }
        System.out.println("");
    }

    public static int findRowMin(int[][] userMatrix)
    {

        int[] minRowMatrix = new int[userMatrix[0].length];
        for(int i = 0 ; i < userMatrix.length ; i++)
        {
            int min = Integer.MAX_VALUE;
            for(int j = 0 ; j < userMatrix.length ; j++)
            {
                if(userMatrix[i][j] < min)
                {
                    min = userMatrix[i][j];
                    minRowMatrix[i] = min;
                }
            }

        }
        System.out.println("Min Value Array Is :::::::::: ");

        
        for(int i = 0 ; i < userMatrix[0].length ; i++)
        {
            System.out.print(minRowMatrix[i] + ",");
        }
        System.out.println();
        System.out.println();

        int maxPoint = Integer.MIN_VALUE;
        for (int i = 0; i < minRowMatrix.length; i++) {
            if(maxPoint < minRowMatrix[i])
            {
                maxPoint = minRowMatrix[i];
            }
        }
        return maxPoint;

        

    
    }

    public static int findColMax(int[][] userMatrix)
    {
         int[] minColMatrix = new int[userMatrix[0].length];
        for(int i = 0 ; i < userMatrix.length ; i++)
        {
            int min = Integer.MIN_VALUE;
            for(int j = 0 ; j < userMatrix.length ; j++)
            {
                if(userMatrix[j][i] > min)
                {
                    min = userMatrix[j][i];
                    minColMatrix[i] = min;
                }
            }

        }
        System.out.println("MaX Value Array Is :::::::::: ");

        
        for(int i = 0 ; i < userMatrix.length ; i++)
        {
            System.out.print(minColMatrix[i] + ",");
        }
        System.out.println();
        System.out.println();

        int minPoint = Integer.MAX_VALUE;
        for (int i = 0; i < minColMatrix.length; i++) {
            if(minPoint > minColMatrix[i])
            {
                minPoint = minColMatrix[i];
            }
        }

        return minPoint;
    }

    public static void displayMatrix(int[][] matrix)
    {
        System.out.println();
        for(int i = 0 ; i < matrix.length ; i++)
        {
            for(int j = 0 ; j < matrix.length ; j++)
            {
                System.out.print(matrix[i][j]  + ",");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static  int[][] getMatrixArrayFromUser()
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Size Of Matrix ::::::::::: ");
        int size = sc.nextInt();

        int matrix[][] = new int[size][size];
        System.out.println("Enter Matrix Value :::::::::::::::: ");

        for(int i = 0 ; i < matrix.length ; i++)
        {
            for(int j = 0 ; j < matrix.length ; j++)
            {
                
                System.out.print("Enter Value Of Matrix[ " + i + " ] , [ " + j + " ]  ::::::::::: ");
                matrix[i][j] = sc.nextInt();
            }
            System.out.println();
        }
        System.out.println();
        return matrix;
    }


}
