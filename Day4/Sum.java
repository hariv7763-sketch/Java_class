public class Sum {
    public static void main(String[] args) {
        System.out.println(abaraka(5879462));
    }

    public static int abaraka(int n) {
        int count = 0;

        while (n > 0) {
            int last = n % 10;

            if (last % 2 == 0) {
                count++;
            }

            n = n / 10;
        }

        return count;
    }
}

