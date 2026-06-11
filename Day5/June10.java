package Day5;

public class June10 {

    public static void main(String[] args) {

        int[] arr = { 2, 4, 8, 9, 5, 1 };

        int ans = 2;
        boolean a = linearSearch(arr, ans);
        if (a == false) {
            System.out.println("not found");

        } else {
            System.out.println("found");
        }

    }

    public static boolean linearSearch(int[] arr, int a) {
        boolean f = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == a) {
                f = true;
                break;
            }
        }
        return f;
    }
}
