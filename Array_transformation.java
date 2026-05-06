import java.util.Arrays;

public class Array_transformation {
    public static int steps(int N,int[] A,int K){
        int count=0;
        int rem=A[0]%K;
        Arrays.sort(A);
        for(int i=0;i<N;i++){
            if(A[i]%K==rem){
                int median =A[N/2];
                count=count+Math.abs((median-A[i])/K);
            }
            else return -1;
        }
        return count;
    }
    public static void main(String[] args) {
        int[] arr={2,4,6,8,10}; 
        System.out.println(steps(5,arr,2));
    }
}
