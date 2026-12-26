import java.util.*;

public class quick_revision{
   public static void main(String Args[]){
     Scanner sc=new Scanner(System.in);
     int sd=sc.nextInt();
     int rev=0;
     while(sd>0){
      int id=sd%10;// getting last number
      rev=(rev*10)+id;//gng towards left 
      System.out.println(id);
      sd=sd/10;
     }
     System.out.print(rev);
   


   int n = sc.nextInt();
   boolean isPrime=true;
   if (n==2) {
      System.out.println(n+"is prime");
   }
   else{
    for(int i=2;i<n-1;i++){
      if (n%i==0) {
        isPrime=false;
      }
    }
    if (isPrime) {
      System.out.println("is prime");
    }
    else
    {
      System.out.println("is not prime");
    }
   }


   int numbers[]={23,12,54,42,657523,43,6662};
   int p=linearSearch(numbers);
   if (p==-1) {
        System.out.println("not found");
      }else{
        System.out.println("The number found at"+p);
      }

  System.out.println("largest number is "+findlargsts(numbers));
  
  System.out.println("enter the key");
  int xk=sc.nextInt();
  int index = bianrySearchs(numbers, xk);
}

public static int linearSearch (int numbers[]) {
  int key=23;
  for(int p=0;p<numbers.length-1;p++){
    if (numbers[p]==key) {
      return p;
    }
  }
      return -1;
  
}

public static int findlargsts(int number[]){
  int large=Integer.MIN_VALUE;
  int small=Integer.MAX_VALUE;
  for(int i=0;i<number.length;i++){
    if (number[i]>large) {
      large=number[i];
    }
    if (number[i]<small) {
      small=number[i];
    }
  }System.out.println("The smallest number is"+small);
  return large;
}

public static int bianrySearchs(int numbers[], int xk) {
  int low=0;
  int high=numbers.length-1;
  while (low<=high){
    int mid=(low+high)/2;
    if (numbers[mid]==xk) {
      return mid;
    }
    if (numbers[mid]<xk) {
      low=mid+1;
        }else{
            high=mid-1;
    }
  }return -1;

}

}
