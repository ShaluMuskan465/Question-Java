import java.util.Arrays;
public class Count_Frequency {
    public static void main(String[] args) {
            int[] arr = {10, 20, 10, 30, 20, 10, 40, 30,40};

            Arrays.sort(arr);
            int count = 1;
            for (int i = 0; i <arr.length -1; i++) {
                if (arr[i] == arr[i + 1]) {
                    count++;
                } else {
                    System.out.println(arr[i] + " occurs " + count + " times");
                    count = 1;
                }
            }
            System.out.println(arr[arr.length - 1] + " occurs " + count+ " times");
        }
}

