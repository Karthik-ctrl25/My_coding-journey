package BITMANULAPTION;

public class bit_operations {
    public static int get_ith(int n,int i){
        int bitmask=1<<i;
        if ((n&bitmask)==0) {
            return 0;
        }
        else{
            return 1;
        }
        
    }
    public static int set_ith(int n,int i){
        int bitmask=1<<i;
        return n|bitmask;
    }
    public static int clear_ith(int n,int i){
        int bitmask=~(1<<i);
        return n&bitmask;
    }
    public static int update_ith(int n,int i,int newbit){
        n=clear_ith(n, i);
        int bitmask=newbit<<i;
        return n|bitmask;
    }
    public static void main(String[] args) {
        System.out.println(get_ith(10, 2));
        System.out.println(set_ith(8, 2));
        System.out.println(set_ith(10, 1));
        System.out.println(update_ith(13, 2, 0) );
    }
}
