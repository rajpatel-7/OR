public class Simplex_Method {

    int constraint[][] = 
        {
           {1,4,1,0,0,24},
           {3,1,0,1,0,21},
           {1,1,0,0,1,9}
        };

        int cb[] = {0,0,0};
        int cj[] = {2,5,0,0,0,0};

    public static void main(String[] args) {
        Simplex_Method s1 = new Simplex_Method();
        int maxProfit = s1.calc_simplex();
        System.out.println("Your Max Profit Is ::::: "  +  maxProfit);
    }

    public int calc_simplex()
    {
        
        while (true) {
           int zi[] =  calc_zi();
        }
    }

        public int[] calc_zi()
        {
            int a[] = {1,5};
            for(int i = 0 ; i < constraint[0].length ; i++)
            {
                for()
                {
                     
                }
            }
            return a;
        }
}
