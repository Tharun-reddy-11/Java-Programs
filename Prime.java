import java.nio.charset.MalformedInputException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

import javax.xml.parsers.FactoryConfigurationError;

public class Prime {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    int L = scan.nextInt();
    int R = scan.nextInt();
    System.out.println(rangePrimes(L, R));
  }
  public static ArrayList<Integer> rangePrimes(int L, int R){
    int limit = (int) Math.sqrt(R);
    ArrayList<Integer> primes = fun(limit);
    ArrayList<Integer> result = new ArrayList<>();
    boolean[] prime = new boolean[R-L+1];
    Arrays.fill(prime, true);
    if(L==0){
      prime[0] = false;
    }
    if(L<=1 && R>=1){
      prime[1-L] = false;
    }
    for(int p:primes){
      int start = Math.max(p*p, ((L+p-1)/p)*p);
      for(int i=start;i<=R;i+=p){
        prime[i-L] = false;
      }
    }
    for(int i=0;i<prime.length;i++){
      if(prime[i]){
        result.add(i+L);
      }
    }
    return result;
  }
  public static ArrayList<Integer> fun(int limit){
    ArrayList<Integer> result = new ArrayList<>();
    boolean[] prime = new boolean[limit+1];
    for(int i=0;i<=limit;i++){
      prime[i] = true;
    }
    if(limit>=0){
      prime[0] = false;
    }
    if(limit>=1){
      prime[1] = false;
    }
    prime[0] = false;
    prime[1] = false;
    for(int i=2;i*i<=limit;i++){
      if(prime[i]){
        for(int j=i*i;j<=limit;j+=i){
          prime[j] = false;
        }
      }
    }
    for(int i=2;i<=limit;i++){
      if(prime[i]){
        result.add(i);
      }
    }
    return result;
  }
}
