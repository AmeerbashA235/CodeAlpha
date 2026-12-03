import java.util.*;
class activity{
    int s,f;
    activity(int s,int f){
        this.s=s;
        this.f=f;
    }
}
public class greedy{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number of activites: ");
        int n=sc.nextInt();
        activity[] act=new activity[n];
        System.out.println("Enter start and finish times: ");
        for(int i=0;i<n;i++){
            int s=sc.nextInt();
            int f=sc.nextInt();
            act[i]=new activity(start, finish);
        }
        Arrays.sort(act,(a1,a2)->a1.f-a2.f);
        System.out.println("\nSelected activities: ");
        int i=0;
        System.out.println("Activity "+(i+1)+": ("+act[i].s+","+act[i].f+")");
        for(int j=1;j<n;j++){
    }
}