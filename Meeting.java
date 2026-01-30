import java.util.*;
public class Meeting{
    public static void main(String args[]){
        int[][] arr={
            {1,2},
            {3,4},
            {0,6},
            {5,7},
            {8,9},
            {5,9},
        };
        Arrays.sort(arr,(a,b)->a[1]-b[1]);
        // for(int i = 0; i < arr.length; i++) {
        //     for(int j=0;j<2;j++){
        //         System.err.println(arr[i][j]);
        //     }
            
        // }
        int meeting=1;
        int previous=arr[0][1];
        for(int i=1;i<arr.length;i++){
            int current=arr[i][0];
            if(previous<=current){
            meeting++;
            previous=arr[i][1];
            }
        }
        System.out.print(meeting);

    }
}