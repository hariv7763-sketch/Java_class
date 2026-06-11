package Day4 ;

public class June8 {
 public static int countevendigits(int n) {
    int count =10;
    while(n>0){
        int last =n%10;
        if(last%2==0){
            count++;
    }
      n=n/10;
 }
 return count ;
}
}