import java.util.*;

public class LeastCostMethod {
    int supply[] = new int[3];
    int demand[] = new int[4];
    int cost[][] = new int[3][4];
    int allocation[][] = new int[3][4];
    boolean used[][] = new boolean[3][4];

    public static void main(String[] args) {
        LeastCostMethod lcm = new LeastCostMethod();
        lcm.getInput();
        lcm.solveLeastCost();
    }

    public void getInput() {
        Scanner sc = new Scanner(System.in);

        for (int d = 0; d < 4; d++) {
            System.out.print("Enter Demand of WorkHouse " + d + " :: ");
            demand[d] = sc.nextInt();
        }

        for (int s = 0; s < 3; s++) {
            System.out.print("Enter Supply of Factory " + s + " :: ");
            supply[s] = sc.nextInt();
        }

        System.out.println("Enter Cost Matrix:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("Cost[" + i + "][" + j + "] = ");
                cost[i][j] = sc.nextInt();
            }
        }
    }

    public void solveLeastCost() {
        int totalCost = 0;
        int m = 3, n = 4;

        while (true) {
            // Find least cost cell
            int min = Integer.MAX_VALUE;
            int row = -1, col = -1;

            for (int i = 0; i < m; i++) {
                if (supply[i] == 0) continue;
                for (int j = 0; j < n; j++) {
                    if (demand[j] == 0 || used[i][j]) continue;
                    if (cost[i][j] < min) {
                        min = cost[i][j];
                        row = i;
                        col = j;
                    }
                }
            }

            if (row == -1 || col == -1) break; // All cells used

            int alloc = Math.min(supply[row], demand[col]);
            allocation[row][col] = alloc;
            totalCost += alloc * cost[row][col];

            supply[row] -= alloc;
            demand[col] -= alloc;

            if (supply[row] == 0) {
                for (int j = 0; j < n; j++)
                    used[row][j] = true;
            }

            if (demand[col] == 0) {
                for (int i = 0; i < m; i++)
                    used[i][col] = true;
            }
        }

        // Display allocation and cost
        System.out.println("\nAllocation Matrix:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(allocation[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("\nTotal Transportation Cost: " + totalCost);
    }
}
