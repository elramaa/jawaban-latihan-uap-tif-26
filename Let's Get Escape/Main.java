import java.util.*;

public class Main {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);

    int diceNumber = sc.nextInt();
    String netral = sc.next();
    int depth = sc.nextInt();

    int sum = 0;
    switch(netral){
      case "ganjil": sum = sumEvenUntil(diceNumber); break;
      case "genap": sum = sumOddUntil(diceNumber); break;
      case "null": sum = sumEvenUntil(diceNumber) + sumOddUntil(diceNumber); break;
    }

    if(sum % 2 == 0) sum += 10;
    else sum *= 3;

    if(sum >= depth){
      System.out.printf("You have successfully escaped %d-depth labyrinth in %d steps !", depth, sum);
    }else{
      System.out.printf("You have been trapped !, need %d more step to escape !", depth - sum);
    }

    sc.close();
  }

  static int sumEvenUntil(int n){
    int sum = 0;
    for(int i = 2; i <= n; i += 2) sum += i;  
    return sum;
  }

  static int sumOddUntil(int n){
    int sum = 0;
    for(int i = 1; i <= n; i += 2) sum += i;  
    return sum;
  }
}
