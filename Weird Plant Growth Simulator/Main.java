/*
  Nama Lengkap: Rama El Maulana Agung
  NIM: 265150201111046
*/

import java.util.Scanner;

// ===== MOOD CLASS =====
class Mood {
  // DEKLARASIKAN PROPERTI/VARIABEL BERSIFAT PRIVATE UNTUK MENYIMPAN NAMA MOOD DAN GROWTH AMOUNT
  private String name;
  private int growthAmount;

  public Mood(String name, int growthAmount) {
    this.name = name;
    this.growthAmount = growthAmount;
  }

  public String getName() {
    return name;
  }

  public int getGrowthAmount() {
    return growthAmount;
  }
}

// ===== WEIRD PLANT =====
class WeirdPlant {
  private String name;
  private int growth;
  private int sunlight;
  private Mood mood;

  public WeirdPlant(String name) {
    this.name = name;
    growth = 0;
    sunlight = 0;
    mood = new Mood("Droopy", 1);
  }

  private void updateMood() {
    if(sunlight < 30) mood = new Mood("Droopy", 1);
    else if(sunlight <= 70) mood = new Mood("Okay", 3);
    else mood = new Mood("Thriving", 5);
  }

  // ==== EXPOSE TO SUN ====
  public void exposeToSun(int hours) {
    sunlight += hours * 5;
    if(sunlight > 100) sunlight = 100;
    if(sunlight < 0) sunlight = 0;
    updateMood();
    System.out.printf("Tanaman terkena sinar matahari selama %d jam.%n", hours);
  }

  // ==== GROW ====
  public void grow() {
    int plus = mood.getGrowthAmount();
    int loss = 3 * mood.getGrowthAmount();
    growth += plus;
    sunlight = (int)Math.max(0, sunlight - loss);
    updateMood();
    System.out.printf("Tanaman tumbuh sebanyak %d poin!%nCahaya matahari berkurang sebanyak %d poin.%n", plus, loss);
  }

  // ==== SHOW STATUS ====
  public void status() {
    System.out.println("=================================");
    System.out.printf("Nama Tanaman : %s%n", name);
    System.out.printf("Pertumbuhan : %d%n", growth);
    System.out.printf("Cahaya Matahari: %d%n", sunlight);
    System.out.printf("Mood Tanaman : %s%n", mood.getName());
    System.out.println("=================================");
  }
}

// ===== MAIN SIMULATION =====
public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String name = sc.next();
    WeirdPlant plant = new WeirdPlant(name);
    int pilihan;
    do{
      pilihan = sc.nextInt();
      switch(pilihan){
        case 1: {
          int h = sc.nextInt();
          plant.exposeToSun(h);
          break;
        }
        case 2: plant.grow(); break;
        case 3: plant.status(); break;
        case 4: break;
      }
    }while(pilihan != 4);
    // CEK PILIHAN USER:
    // - JIKA 1: BACA JUMLAH JAM SINAR MATAHARI → JALANKAN exposeToSun
    // - JIKA 2: JALANKAN grow
    // - JIKA 3: TAMPILKAN STATUS TANAMAN
    // - JIKA 4: KELUAR DARI LOOP
    // - JIKA INPUT TIDAK VALID: ABAIKAN
    sc.close();
  }
}
