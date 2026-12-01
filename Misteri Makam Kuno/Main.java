import java.util.*;

public class Main {

  public static final int LETTER_COUNT = 26;

  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int[] letterCounter;

    String word = sc.next();

    letterCounter = countLetter(word);
    int permutation = countPermutations(letterCounter, word.length());
    boolean palindrome = canItFormPalindrome(letterCounter);
    
    System.out.printf("Jumlah Kombinasi Unik: %d\n", permutation);
    if(palindrome) System.out.println("Sandi keseimbangan ditemukan! Pintu bisa dibuka");
    else System.out.println("Tidak ditemukan sandi keseimbangan! Segera evakuasi makam!");

    sc.close();
  }

  public static boolean canItFormPalindrome(int[] letterCounter){
    int odd = 0;
    for(int x: letterCounter){
      if(x % 2 == 1) odd++;
    }
    return odd <= 1;
  }

  public static int[] countLetter(String word){
    int[] letterCounter = new int[LETTER_COUNT];
    for(int i = 0; i < word.length(); ++i){
      char c = word.charAt(i);
      letterCounter[c - 'a']++;
    }
    return letterCounter;
  }

  public static int countPermutations(int[] letterCounter, int n){
    int result = factorial(n);
    for(int i = 0; i < LETTER_COUNT; ++i) result /= factorial(letterCounter[i]);
    return result;
  }

  public static int factorial(int n){
    if(n <= 1) return 1;
    return n * factorial(n-1);
  }
}
