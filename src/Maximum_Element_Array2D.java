public class Maximum_Element_Array2D {
    public static void main(String[] args){
        int[][] element={
                {23,34,56,78},
                {100,98},
                {10,90,50},
        };
        int ans=result(element);
        System.out.println(ans);
    }
    static int result(int[][] element){
        if(element.length==0){
            return -1;
        }
        int max=element[0][0];
        for(int row=0;row< element.length;row++){
            for(int col=0;col<element[row].length;col++){
                if(element[row][col]>max){
                    max = element[row][col];
                }
            }

        }
        return max;

    }
}
