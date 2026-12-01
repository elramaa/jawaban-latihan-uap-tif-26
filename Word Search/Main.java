import java.util.*;

public class Main {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);

    int m = sc.nextInt();
    int n = sc.nextInt();
    String[] grid = new String[m];
    for(int i = 0; i < m; ++i) grid[i] = sc.next();
    String word = sc.next();

    int countLR = countWordLR(word, grid, m, n);
    int countRL = countWordRL(word, grid, m, n);
    int countUD = countWordUD(word, grid, m, n);
    int countDU = countWordDU(word, grid, m, n);

    int totalCount = countLR + countRL + countUD + countDU;
    int point = countLR + countRL * 2 + countUD * 3 + countDU * 4;
    int reward = point * 10000;

    System.out.printf("Total Kata: %d\n", totalCount);
    System.out.printf("Total Poin: %d\n", point);
    System.out.printf("Selamat! Kamu mendapatkan hadiah sebesar Rp%d.\n", reward);

    sc.close();
  }

  public static int countWordLR(String word, String[] grid, int m, int n){
    int count = 0;
    int current = 0;
    for(int i = 0; i < m; ++i){
      current = 0;
      for(int j = 0; j < n; ++j){
        if(grid[i].charAt(j) == word.charAt(current)) current++;
        else {
          current = 0;
          if(grid[i].charAt(j) == word.charAt(current)) current++;
        }
        if(current == word.length()){
          count++;
          current = 0;
        }
      }
    }
    return count;
  }

  public static int countWordRL(String word, String[] grid, int m, int n){
    int count = 0;
    int current = 0;
    for(int i = 0; i < m; ++i){
      current = 0;
      for(int j = n - 1; j >= 0; --j){
        if(grid[i].charAt(j) == word.charAt(current)) current++;
        else{
          current = 0;
          if(grid[i].charAt(j) == word.charAt(current)) current++;
        }
        if(current == word.length()){
          count++;
          current = 0;
        }
      }
    }
    return count;
  }

  public static int countWordUD(String word, String[] grid, int m, int n){
    int count = 0;
    int current = 0;
    for(int i = 0; i < n; ++i){
      current = 0;
      for(int j = 0; j < m; ++j){
        if(grid[j].charAt(i) == word.charAt(current)) current++;
        else{
          current = 0;
          if(grid[j].charAt(i) == word.charAt(current)) current++;
        }
        if(current == word.length()){
          count++;
          current = 0;
        }
      }
    }
    return count;
  }

  public static int countWordDU(String word, String[] grid, int m, int n){
    int count = 0;
    int current = 0;
    for(int i = 0; i < n; ++i){
      current = 0;
      for(int j = m - 1; j >= 0; --j){
        if(grid[j].charAt(i) == word.charAt(current)) current++;
        else{
          current = 0;
          if(grid[j].charAt(i) == word.charAt(current)) current++;
        }
        if(current == word.length()){
          count++;
          current = 0;
        }
      }
    }
    return count;
  }
}
