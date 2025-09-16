public class Second_Largest_Element_InArray {
    public static void main(String[] args) {
        int[] arr = {10,20,30,-30,-40,68,25};

        int ans = second_largest(arr);
        System.out.println(ans);

    }

    static int second_largest(int[] arr) {
        int ans = arr[0];
        int b = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > ans) {
                ans = arr[i];
                b = i;
            }

            for (int j = 0; j < arr.length; j++) {

                if (j == b) {
                    continue;
                }

                if (arr[j] > ans) {
                    ans = arr[j];
                    return ans;
                }


            }

        }

        return -1;
    }
}
