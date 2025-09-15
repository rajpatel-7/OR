import java.util.Arrays;
public class Vogle {

        int supply[] = {500,300,200};
        int demand[] = {180,150,350,320};
        int array[][] = {
            {12,10,12,13},
            {7,11,8,14},
            {6,16,11,7}
        };
        int finalArray[][] = {};
        int penaltyOfRow[] = {};
        int penaltyOfCol[] = {};
        int sortArray[] = {};

    public static void main(String[] args) {
        Vogle vl = new Vogle();
        vl.calcPenalty();
    }


    public void calcPenalty()
    {
        int min1;
        int min2;
        int pnlty;
        for(int i = 0; i < 3; i++){
            for(int j = 0 ; j < 4 ; j++ )
            {
                sortArray[j] = array[i][j];
            }
                Arrays.sort(sortArray);
                min1 = sortArray[0];
                min2 = sortArray[1];
                pnlty = min2 - min1;
                penaltyOfRow[i] = pnlty;
        }
        
        for(int m = 0; m < 3 ; m++)
        {
            for(int n = 0 ; n < 4; n++)
            {
                sortArray[n] = array[n][m];
            }
                Arrays.sort(sortArray);
                min1 = sortArray[0];
                min2 = sortArray[1];
                pnlty = min2 - min1;
                penaltyOfCol[m] = pnlty;
        
    


        for(int k = 0 ; k < 3 ; k++)
        {
            System.out.println(penaltyOfRow[k]+ " ");
        }

        System.out.println("Colll :::::::::::::::");
        for(int v = 0 ; v < 3 ; v++)
        {
            System.out.println(penaltyOfCol[v]+ " ");
        }


    }

    
}
