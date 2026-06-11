public class d3 {
    public static void main(String[] args){
        int l=5,i,j,b=4;
        for(i=0;i<l;i++){
            for(j=0;j<b;j++){
                if(i%2==0)
                    System.out.print("* ");
                else
                    System.out.print("# ");
            }
            System.out.println();
        }
    }
    
}