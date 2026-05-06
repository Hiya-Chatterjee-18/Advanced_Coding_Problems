public class Cyclic_Substring_Maximum_Sum {
    public static int maxSum(String str){
        String t=str+str;
        int len=str.length();
        int max=0;
        for(int i=0;i<len;i++){
            String temp="";
            int sum=0;
            for(int j=i;j<i+len;j++){
                char ch=t.charAt(j);
                if(temp.indexOf(ch)!=-1)
                break;
                else{
                    temp=temp+ch;
                    sum=sum+(ch-'a'+1);
                }
            }
            if(sum>max)
            max=sum;
        }
        return max;
    }
    public static void main(String[] args){
       System.out.println(maxSum("dbaccd")) ;
    }
}