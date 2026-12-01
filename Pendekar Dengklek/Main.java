import java.util.*;

public class Main {

  static final String[] NAMA_JURUS = {"Pukulan Ringan", "Pukulan Berat", "Sentilan Jari"};
  static final int[] DAMAGE_JURUS = {30, 50, 15};
  static final int JUMLAH_JURUS = 3;
  
  static Scanner sc = new Scanner(System.in);

  public static void main(String[] args){

    int hpBoss = sc.nextInt();
    int staminaAwal = sc.nextInt();
    int ronde[] = new int[staminaAwal];

    for(int i = 0; i < staminaAwal; ++i) ronde[i] = sc.nextInt(); 

    System.out.printf("Status: Boneka Latihan (%d HP)\n", hpBoss);
    System.out.printf("Kamu punya %d Stamina untuk menghancurkannya!\n", staminaAwal);

    int stamina = staminaAwal;
    for(int i = 0; i < staminaAwal; ++i){
      tampilkanMenuSerangan();
      
      int damage = hitungDamageJurus(ronde[i]);
      hpBoss -= damage;
      if(damage > 0) stamina--;

      tampilkanHasilSerangan(damage, hpBoss, stamina);
    }

    cetakSeparator();
    System.out.print(hpBoss <= 0 ? "HASIL: SUKSES!" : "HASIL: GAGAL! Kamu kelelahan.");

    sc.close();
  }

  static void tampilkanMenuSerangan(){
    cetakSeparator();
    System.out.println("Pilih Serangan:");
    for(int i = 0; i < JUMLAH_JURUS; ++i){
      System.out.printf("%d. %s (Dmg: %d)\n", i, NAMA_JURUS[i], DAMAGE_JURUS[i]);
    }
    System.out.println();
  }

  static void tampilkanHasilSerangan(int damage, int hpBoss, int stamina){
    System.out.printf(">> DUAR! Boneka terkena %d damage.\n", damage);
    System.out.printf(">> Sisa HP Boneka: %d\n", hpBoss);
    System.out.printf(">> Sisa Stamina: %d\n", stamina);
  }

  static void cetakSeparator(){
    System.out.println("=================================");
  }

  static int hitungDamageJurus(int indeksJurus){
    int[] damageJurus = {30, 50, 15};
    if(indeksJurus >= 3) return 0;
    return damageJurus[indeksJurus];
  }
}
