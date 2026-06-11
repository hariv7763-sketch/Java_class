package Day4;

public class June9AN {
    public static void main(String[] args) {
        June9AN.printPrime(76);
    }

    public static void printPrime(int num) {
        for (int i = 1; i <= num / 2; i++) {
            if (num % i == 0) {
                System.out.println(i);
            }
        }
    }
}
