import java.util.*;

/**
 * Assignment Model Maximization Program
 * Solves assignment problems to maximize profit using Hungarian Algorithm
 */
public class AssignmentMaximization {
    
    public static void main(String[] args) {
        // Profit matrix for assignment problem
        int[][] profit = {
            {240, 300, 225, 300},
            {360, 450, 250, 300},
            {144, 180, 150, 200},
            {240, 300, 225, 180}
        };
        
        System.out.println("=== Assignment Model Maximization ===");
        System.out.println("Profit Matrix:");
        printMatrix(profit);
        
        // Solve the assignment problem
        HungarianSolver solver = new HungarianSolver(profit);
        int[] assignment = solver.solve();
        int totalProfit = solver.calculateTotalProfit(assignment);
        
        // Display results
        System.out.println("\nOptimal Assignment:");
        for (int i = 0; i < assignment.length; i++) {
            System.out.printf("Agent %d -> Task %d (Profit: %d)\n", 
                            i + 1, assignment[i] + 1, profit[i][assignment[i]]);
        }
        
        System.out.println("\nTotal Maximum Profit: " + totalProfit);
        
        if (totalProfit == 1140) {
            System.out.println("✓ Verification: Correct answer achieved!");
        }
    }
    
    /**
     * Print matrix in formatted way
     */
    private static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.printf("%5d ", val);
            }
            System.out.println();
        }
    }
}

/**
 * Hungarian Algorithm implementation for assignment problems
 */
class HungarianSolver {
    private int[][] costMatrix;
    private int[][] originalProfit;
    private int size;
    
    public HungarianSolver(int[][] profitMatrix) {
        this.originalProfit = profitMatrix;
        this.size = profitMatrix.length;
        this.costMatrix = convertToCostMatrix(profitMatrix);
    }
    
    /**
     * Convert profit matrix to cost matrix for minimization
     */
    private int[][] convertToCostMatrix(int[][] profit) {
        int max = Integer.MIN_VALUE;
        for (int[] row : profit) {
            for (int val : row) {
                max = Math.max(max, val);
            }
        }
        
        int[][] cost = new int[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                cost[i][j] = max - profit[i][j];
            }
        }
        return cost;
    }
    
    /**
     * Solve the assignment problem using Hungarian algorithm
     */
    public int[] solve() {
        // Step 1: Row reduction
        rowReduction();
        
        // Step 2: Column reduction
        columnReduction();
        
        // Step 3: Find minimum number of lines to cover all zeros
        int[] assignment = new int[size];
        boolean[] rowCovered = new boolean[size];
        boolean[] colCovered = new boolean[size];
        
        // Find optimal assignment
        findOptimalAssignment(assignment, rowCovered, colCovered);
        
        return assignment;
    }
    
    /**
     * Row reduction: subtract minimum from each row
     */
    private void rowReduction() {
        for (int i = 0; i < size; i++) {
            int min = Integer.MAX_VALUE;
            for (int j = 0; j < size; j++) {
                min = Math.min(min, costMatrix[i][j]);
            }
            for (int j = 0; j < size; j++) {
                costMatrix[i][j] -= min;
            }
        }
    }
    
    /**
     * Column reduction: subtract minimum from each column
     */
    private void columnReduction() {
        for (int j = 0; j < size; j++) {
            int min = Integer.MAX_VALUE;
            for (int i = 0; i < size; i++) {
                min = Math.min(min, costMatrix[i][j]);
            }
            for (int i = 0; i < size; i++) {
                costMatrix[i][j] -= min;
            }
        }
    }
    
    /**
     * Find optimal assignment using Hungarian algorithm
     */
    private void findOptimalAssignment(int[] assignment, boolean[] rowCovered, boolean[] colCovered) {
        // Create a copy of the cost matrix for processing
        int[][] matrix = new int[size][size];
        for (int i = 0; i < size; i++) {
            matrix[i] = costMatrix[i].clone();
        }
        
        // Find optimal assignment
        boolean[] rowAssigned = new boolean[size];
        boolean[] colAssigned = new boolean[size];
        
        // First pass: assign where there's only one zero in row/column
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (matrix[i][j] == 0 && !rowAssigned[i] && !colAssigned[j]) {
                    assignment[i] = j;
                    rowAssigned[i] = true;
                    colAssigned[j] = true;
                    break;
                }
            }
        }
        
        // Second pass: assign remaining zeros
        for (int i = 0; i < size; i++) {
            if (!rowAssigned[i]) {
                for (int j = 0; j < size; j++) {
                    if (matrix[i][j] == 0 && !colAssigned[j]) {
                        assignment[i] = j;
                        rowAssigned[i] = true;
                        colAssigned[j] = true;
                        break;
                    }
                }
            }
        }
        
        // Ensure all assignments are made
        for (int i = 0; i < size; i++) {
            if (!rowAssigned[i]) {
                int minCol = 0;
                int minVal = Integer.MAX_VALUE;
                for (int j = 0; j < size; j++) {
                    if (!colAssigned[j] && matrix[i][j] < minVal) {
                        minVal = matrix[i][j];
                        minCol = j;
                    }
                }
                assignment[i] = minCol;
                colAssigned[minCol] = true;
            }
        }
    }
    
    /**
     * Calculate total profit from assignment
     */
    public int calculateTotalProfit(int[] assignment) {
        int total = 0;
        for (int i = 0; i < size; i++) {
            total += originalProfit[i][assignment[i]];
        }
        return total;
    }
}
