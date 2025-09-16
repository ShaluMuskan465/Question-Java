public class Minimum_Element_Array2D {
    public static void main(String[] args){
        int[][] element={
                {23,34,56,78},
                {10,98},
                {100,90,50},
        };
        int ans=result(element);
        System.out.println(ans);
    }
    static int result(int[][] element){
        if(element.length==0){
            return -1;
        }
        int min=element[0][0];
        for(int row=0;row< element.length;row++){
            for(int col=0;col<element[row].length;col++){
                if(element[row][col]<min){
                    min = element[row][col];
                }
            }

        }
        return min;

    }
}

