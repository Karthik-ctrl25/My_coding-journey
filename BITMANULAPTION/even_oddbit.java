package BITMANULAPTION;

public class even_oddbit {
    
    public  static void odd_or_even(int n){
        int bitmask=1;
        if ((n&bitmask)==0) {
            System.out.println("it is even");
        }
        else{
            System.out.println("it is odd");
        }
    }
    public static void main(String[] args) {
        odd_or_even(3);
        odd_or_even(8);
        odd_or_even(11);
    }
}
