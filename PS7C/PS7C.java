import java.util.*;
import java.util.Scanner;
public class PS7C{
    public static void main(String[] args){
        ArrayList<Integer> n = Q1(100);
        for (int i=0;i<n.size();i++){
            System.out.print(n.get(i)+" ");
        }
    }
    
    public static ArrayList<Integer> Q1(int n){
        int p=2;
        ArrayList<Integer> arr = new ArrayList();
        for (int i=2;i<=n;i++){
            arr.add(i);
        }
        int ind=0;
        while (ind<arr.size()){
            int i=ind+1;
            p=arr.get(ind);
            while(i < arr.size()){
                int curnum=arr.get(i);
                if (curnum % p == 0){
                    arr.remove(i);
                }else{
                    i++;
                }
            }
            ind++; 
        }
        return arr;
    }
    
     public static void Q2(int n){
        ArrayList<Integer>list=Q1(n);
        for(int i=0;i<list.size();i++){
            for(int j=i;j<list.size();j++){
                if(((int)list.get(i)+(int)list.get(j))==n){
                    System.out.println(n+"="+list.get(i)+"+"+list.get(j));
                }
            }
        }
    }
    
    public static ArrayList<Integer> Q3(ArrayList<Integer> a, ArrayList<Integer> b){
        ArrayList<Integer> sum=new ArrayList<Integer>();
        ArrayList<Integer> lmt1=a;
        ArrayList<Integer> lmt2=b;
        boolean flag=false;
        int size;
        if(lmt2.size()>lmt1.size()){
            size=lmt2.size();
        }else{
            size=lmt1.size();
        }
        for(int i=lmt2.size();i<size;i++){
            lmt2.add(0,0);
        }
        for(int i=lmt1.size();i<size;i++){
            lmt1.add(0,0);
        }
        for(int i=size-1;i>=0;i--){
            int m=0;
            m+=lmt1.get(i)+lmt2.get(i);
            if(flag){
                m+=1;
            }
            if(m>=10){
                flag=true;
            }else{
                flag=false;
            }
            m%=10;
            sum.add(0,m);
        }
        if(flag){
            sum.add(0,1);
        }
        return sum;
    }
}
