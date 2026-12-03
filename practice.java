class practice{
    public static void sum(int x, int y){
        System.out.println(x+y);
    }
    public static int sum1(int x, int y){
        return 16;
    }
    public static void main(String[] args){
        int a = 5, b=10;
        sum(a,b);
        sum1(a,b);
        System.out.println(sum1(a,b)); 
    }
}