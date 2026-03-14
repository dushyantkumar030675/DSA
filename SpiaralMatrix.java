import java.util.*;
public class SpiralMatrix{
    public static void PrintSpiral(int matrix[][]){
        int startRow = 0;
        int startCol = 0;
        int endRow = matrix.length-1 ;
        int endCol = matrix.length- 1;
        
    }
    public staic void main(String args[]){
        int matrix [][]= {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 16}
        }
        PrintSpiral(matrix);
    }
}