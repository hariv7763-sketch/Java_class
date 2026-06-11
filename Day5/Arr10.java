package Day5;

public class Arr10 {

    public static void main(String[] args) {
        int[] arr = new int[] { 10, 20, 30, 40, 50 };
        int average = 0;
        for (int i = 0; i < arr.length; i++) {
            average += arr[i];
        }
        average /= arr.length;
        System.out.println((float) average);
    }
}
