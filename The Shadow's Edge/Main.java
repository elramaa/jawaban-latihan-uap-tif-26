import java.util.Scanner;

class Polisi {
  private String nama;
  private int x;
  private int y;
  private int v;

  Polisi(String nama, int x, int y, int v){
    this.nama = nama;
    this.x = x;
    this.y = y;
    this.v = v;
  }

  public String getNama(){ return nama; }

  public double hitungJarakKe(int x2, int y2){
    return Math.sqrt(Math.pow(x2 - x, 2) + Math.pow(y2 - y, 2));
  }

  public double hitungWaktuKe(int x2, int y2){
    return hitungJarakKe(x2, y2) / v;
  }
}

public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int x = sc.nextInt();
    int y = sc.nextInt();
    int t = sc.nextInt();
    int n = sc.nextInt();

    int ketemu = 0;
    for(int i = 0; i < n; ++i){
      String nama = sc.next();
      int xp = sc.nextInt();
      int yp = sc.nextInt();
      int vp = sc.nextInt();
      Polisi polisi = new Polisi(nama, xp, yp, vp);
      double waktu = polisi.hitungWaktuKe(x, y);
      if(waktu <= t){
        ketemu++;
        System.out.printf("%s berhasil mencapai Shadow dalam waktu %.2f detik.\n", polisi.getNama(), waktu);
      }
    }

    if(ketemu == 0) System.out.println("Misi gagal, tim kehilangan jejak Shadow.");

    sc.close();
  }
}
