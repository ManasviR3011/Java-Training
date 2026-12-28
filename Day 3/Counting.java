class Recursion{
    static void counting(int n)
    {
        //base case 
        //if (n == 0) return;
        //counting(n-1);
        //System.out.println(n+" ");
        if (n==0) return ;

        //Recursive case
        System.out.println(n+"");

        counting(n-1);
    }
    public static void main(String[]args){
        int n = 10;
        counting(n);
    }
}