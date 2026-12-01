import java.util.Scanner;

class Hero {
  String name;
  int hp, atk, def;
  String element;

  // isi constructor dibawah ini sesuai dengan instruksi soal
  public Hero(String name, int hp, int atk, int def, String element) {
    this.name = name;
    this.hp = hp;
    this.atk = atk;
    this.def = def;
    this.element = element;
  }

  // Isi fungsi attack dibawah ini sesuai dengan instruksi soal
  public void attack(Hero enemy, int turn) {
    float damage = 0;

    if(turn % 3 == 0) damage = atk * 1.5F - enemy.def;
    else damage = atk - enemy.def;
    damage = Math.max(0, damage);
    
    enemy.hp -= damage;
    enemy.hp = Math.max(enemy.hp, 0);

    if(turn % 3 == 0) System.out.printf(">>> %s mengeluarkan CRITICAL HIT!%n", name);
    System.out.printf("%s menyerang %s dengan damage: %.1f dan sisa HP %s: %d%n", 
        name, enemy.name, damage, enemy.name, enemy.hp
    );
  }

  // fungsi untuk mengetahui apakah pokemon masih hidup atau tidak?
  public boolean isAlive() {
    return hp > 0;
  }
}

class Arena {
  String name, elementBuff;
  int bonusAtk, bonusDef;

  // Isi constructor sesuai dengan instruksi soal
  public Arena(String name, String elementBuff, int bonusAtk, int bonusDef){
    this.name = name;
    this.elementBuff = elementBuff;
    this.bonusAtk = bonusAtk;
    this.bonusDef = bonusDef;
  }

  public void buff(Hero h) {
    // cek jika hero elemen hero sama dengan element dari arena, maka hero akan terkena buff
    if(h.element.equals(elementBuff)){
      h.atk += bonusAtk;
      h.def += bonusDef;
      System.out.printf("%s diperkuat Arena! (+%d Atk, +%d Def)%n", h.name, bonusAtk, bonusDef);
    }
  }
}
// 3. MAIN CLASS
public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    // Isi sesuai perintah soal
    String nama1 = sc.next();
    int hp1 = sc.nextInt();
    int atk1 = sc.nextInt();
    int def1 = sc.nextInt();
    String element1 = sc.next();

    String nama2 = sc.next();
    int hp2 = sc.nextInt();
    int atk2 = sc.nextInt();
    int def2 = sc.nextInt();
    String element2 = sc.next();

    String namaArena = sc.next();
    String elementBuff = sc.next();
    int bonusAtk = sc.nextInt();
    int bonusDef = sc.nextInt();

    // Buat object untuk hero 1 dan 2
    Hero h1 = new Hero(nama1, hp1, atk1, def1, element1);
    Hero h2 = new Hero(nama2, hp2, atk2, def2, element2);

    // Buat object untuk arena
    Arena arena = new Arena(namaArena, elementBuff, bonusAtk, bonusDef);

    System.out.println("BATTLE START");

    // cek buff dari masing masing hero
    arena.buff(h1);
    arena.buff(h2);

    System.out.println("");

    // buat sistem turn battle
    int turn = 1;
    while(h1.isAlive() && h2.isAlive()){
      System.out.printf("Turn %d:%n", turn);

      h1.attack(h2, turn);

      if(!h2.isAlive()){
        System.out.println();
        break;
      }

      h2.attack(h1, turn);

      System.out.println();

      turn++;
    }

    // cek siapa yang masih hidup, dan tentukan pemenang
    if(h1.isAlive()) System.out.printf("Pemenang: %s%n", h1.name); 
    else if(h2.isAlive()) System.out.printf("Pemenang: %s%n", h2.name); 
    else System.out.printf("Pemenang: %s%n", h1.name); 
  }
}
