import java.util.Scanner ;

class Karyawan {
  public String nama;
  public int[] hariKerja;
  public int jumlahWarning;
  public boolean aktif;

  // Constructor
  Karyawan(String nama, int h1, int h2, int h3) {
    this.nama = nama;
    hariKerja = new int[]{h1, h2, h3};
    jumlahWarning = 0;
    aktif = true;
  }

  // Method untuk mengecek apakah karyawan bekerja pada hari tertentu
  boolean bekerjaDi(int hari) {
    for(int h: hariKerja){
      if(h == hari) return true;
    }
    return false;
  }
}

class Tumbler {
  public String nama;
  public char tipe;
  public int hari;
  
  // Constructor
  Tumbler(String nama, char tipe, int hari) {
    this.nama = nama;
    this.tipe = tipe;
    this.hari = hari;
  }
}

public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();
    Karyawan daftarKaryawan[] = new Karyawan[n];
    for(int i = 0; i < n; ++i){
      String nama = sc.next();
      int h1 = sc.nextInt();
      int h2 = sc.nextInt();
      int h3 = sc.nextInt();
      daftarKaryawan[i] = new Karyawan(nama, h1, h2, h3);
    }

    int k = sc.nextInt();
    Tumbler tumblerHilang[] = new Tumbler[k];
    for(int i = 0; i < k; ++i){
      String nama = sc.next();
      char tipe = sc.next().charAt(0);
      int h = sc.nextInt();
      tumblerHilang[i] = new Tumbler(nama, tipe, h);
    }

    for(Tumbler t: tumblerHilang){
      int jumlahPetugas = 0;

      for(Karyawan kr: daftarKaryawan){
        for(int hariKerja: kr.hariKerja){
          if(hariKerja == t.hari) jumlahPetugas++;
        }
      }

      for(Karyawan kr: daftarKaryawan){
        if(!kr.aktif) continue;
        for(int hariKerja: kr.hariKerja){
          if(hariKerja == t.hari){
            switch(t.tipe){
              case 'A': {
                if(jumlahPetugas % 2 == 0) kr.jumlahWarning++;
                break;
              }
              case 'B': {
                if(jumlahPetugas % 2 == 1) kr.jumlahWarning++;
                break;
              }
              case 'C': {
                if(jumlahPetugas == 1) kr.jumlahWarning++;
                break;
              }
            }
            if(kr.jumlahWarning > 2){
              kr.aktif = false;
              break;
            }
          }
        }
      }
    }

    System.out.println("=== Karyawan Bertahan ===");
    for(Karyawan kr: daftarKaryawan){
      if(!kr.aktif) continue;
      System.out.printf("%s (warning: %d)%n", kr.nama, kr.jumlahWarning);
    }
    
    System.out.println("=== Karyawan Dipecat ===");
    for(Karyawan kr: daftarKaryawan){
      if(kr.aktif) continue;
      System.out.printf("%s (warning: %d)%n", kr.nama, kr.jumlahWarning);
    }
  }
}
