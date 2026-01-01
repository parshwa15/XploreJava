public class pr5 {
    public static void main(String[] args) {
        int[] nos = new int[100];
        int sum = 0;
        for(int i=0;i<100;i++){
            nos[i]=i+1;
        }

        for(int num : nos){
            sum=sum+num;
        }
        System.out.println(sum);
        
    }
}
