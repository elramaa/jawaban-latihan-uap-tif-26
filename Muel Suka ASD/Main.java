import java.util.*;

public class Main {
  // implement our own HashMap
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();
    int t = sc.nextInt();

    HashMap map = new HashMap(n);
    
    String cmd;
    while(t > 0){
      cmd = sc.next();
      switch(cmd){
        case "put": {
          String username = sc.next();
          String password = sc.next();
          map.put(username, password);
          break;
        }
        case "get": {
          String username = sc.next();
          System.out.println(map.get(username));
          break;
        }
        case "read": {
          String username = sc.next();
          System.out.println(map.read(username));
          break;
        }
        case "index": {
          String username = sc.next();
          System.out.println(map.index(username));
          break;
        }
      }
      t--;
    }
    
    sc.close();
  }
}

class HashMap {
  private int capacity;
  private String[] keys;
  private String[] values;
  private int length;

  public HashMap(int capacity){
    this.capacity = capacity;
    keys = new String[capacity];
    values = new String[capacity];
    length = 0;
  }

  public void put(String username, String password){
    keys[length] = username;
    values[length] = encrypt(password);
    length++;
  }

  public String get(String username){
    int idx = index(username);
    if(idx == -1) return null;
    return values[idx];
  }
  
  public String read(String username){
    int idx = index(username);
    if(idx == -1) return null;
    return decrypt(values[idx]);
  }

  public int index(String username){
    for(int i = 0; i < length; ++i){
      if(keys[i].equals(username)) return i;
    }
    return -1;
  }

  private String encrypt(String val){
    String enc = "";
    for(int i = 0; i < val.length(); ++i){
      char c = (char)(val.charAt(i) + 1);
      enc += c;
    }
    return enc;
  }

  private String decrypt(String val){
    String dec = "";
    for(int i = 0; i < val.length(); ++i){
      char c = (char)(val.charAt(i) - 1);
      dec += c;
    }
    return dec;
  }
}
