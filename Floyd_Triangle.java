public  class Floyd_Triangle {
    public static void Floyd_triangle(int n) {
        int counter = 1;
        // outer loop
        for (int i = 1; i <= n; i++){
            for( int j = 1; j <= i; j++){
                System.out.print(counter + " " );
                counter++;
                
            }
            
                System.out.println(" ");
            
           
        }
        
    }

    public static void main(String[] args) {
        Floyd_triangle(5);
    }
}