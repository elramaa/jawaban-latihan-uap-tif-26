import java.util.*;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int even = countEven(n);
        int odd = countOdd(n);
        int diff = Math.abs(odd - even);
        
        if(isPrime(diff) && odd > even) System.out.println("Chaos-Blessed Number");
        else System.out.println("Normal Number");
        
        sc.close();
    }
    
    static int countEven(int n){
        int count = 0;
        while(n > 0){
            int digit = n % 10;
            if(digit % 2 == 0) count++;
            n /= 10;
        }
        return count;
    }
    
    static int countOdd(int n){
        int count = 0;
        while(n > 0){
            int digit = n % 10;
            if(digit % 2 == 1) count++;
            n /= 10;
        }
        return count;
    }
    
    static boolean isPrime(int n){
        boolean yes = n > 1;
        for(int p = 2; p * p <= n; ++p){
            if(n % p == 0){
                yes = false;
                break;
            }
        }
        return yes;
    }
}
