import java.util.*;
public class Platform{
    static int minimum(int[] at,int[] dt,int n){
       int i=1,j=0;
       Arrays.sort(at);
       Arrays.sort(dt);
       int plat=1;
       int max=1;
       while(i<n&&j<n){
        if(at[i]<=dt[j]){
            plat++;
            i++;
        }
        else{
            plat--;
            j++;
        }
        max=Math.max(max,plat);

       }
       return max;
    }
    public static void main(String args[]){
       int[] at={ 900, 940 ,950 ,1100, 1500 ,1800};
       int[] dt={910, 1200, 1120, 1130, 1900 ,2000};
       System.out.print(minimum(at,dt,at.length));
    }
}