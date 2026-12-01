import java.util.Scanner;

public class Main {
  static Scanner sc = new Scanner(System.in);

  public static void main(String[] args) {
    
    Pokemon pokemon1 = inputPokemon();
    Pokemon pokemon2 = inputPokemon();
    Arena arena = inputArena();

    arena.battle(pokemon1, pokemon2);

    sc.close();
  }

  public static Pokemon inputPokemon(){
    String name = sc.next();
    int hp = sc.nextInt();
    int atk = sc.nextInt();
    int def = sc.nextInt();
    String ele = sc.next();
    return new Pokemon(name, hp, atk, def, ele);
  }

  public static Arena inputArena(){
    String name = sc.next();
    String buff = sc.next();
    int bonusAtk = sc.nextInt();
    int bonusDef = sc.nextInt();
    return new Arena(name, buff, bonusAtk, bonusDef);
  }
}

class Pokemon {
  private String name, element;
  private int hp, atk, def;

  Pokemon(String name, int hp, int atk, int def, String ele){
    this.name = name;
    this.hp = hp;
    this.atk = atk;
    this.def = def;
    this.element = ele;
  }

  public String getName(){ return name; }
  public String getElement(){ return element; }
  public int getHp(){ return hp; }
  public int getAtk(){ return atk; }
  public int getDef(){ return def; }

  public void setAtk(int atk){ this.atk = atk; }
  public void setDef(int def){ this.def = def; }

  public void getDamage(int dmg){
    hp = Math.max(0, hp - dmg);
  }

  public void attackBasic(Pokemon p){
    int dmg = Math.max(0, atk - p.getDef());
    p.getDamage(dmg);
  }

  public void attackCritical(Pokemon p){
    int dmg = (int) Math.max(0, atk * 1.5 - p.getDef());
    p.getDamage(dmg);
  }
}

class Arena {
  private String name, buff;
  private int bonusAtk, bonusDef;
  private Pokemon[] pokemon;

  Arena(String name, String buff, int bonusAtk, int bonusDef){
    this.name = name;
    this.buff = buff;
    this.bonusAtk = bonusAtk;
    this.bonusDef = bonusDef;
  }

  public void battle(Pokemon p1, Pokemon p2){
    System.out.println("BATTLE START");
    checkBuff(p1);
    checkBuff(p2);

    int turn = 1;
    while(p1.getHp() > 0 || p2.getHp() > 0){
      System.out.printf("Turn %d\n", turn);
      if(turn % 3 == 0){ // Critical Hit
        System.out.printf(">>> %s mengeluarkan CRITICAL HIT\n", p1.getName());
        printAtk(p1, p2);
        System.out.printf(">>> %s mengeluarkan CRITICAL HIT\n", p2.getName());
        printAtk(p2, p1);
      }else{
        p1.attackBasic(p2);
        printAtk(p1, p2);
        p2.attackBasic(p1);
        printAtk(p2, p1);
      }
      turn++;
    }

    removeBuff(p1);
    removeBuff(p2);
  }

  public void printAtk(Pokemon p1, Pokemon p2){
    System.out.printf("%s menyerang %s dengan damage: %.1f dan sisa HP %s: %d\n",
        p1.getName(), p2.getName(), p1.getAtk(), p2.getHp(), p2.getName()
    );
  }

  public void checkBuff(Pokemon p){
    if(!buff.equals(p.getElement())) return;
    giveAtkBuff(p);
    giveDefBuff(p);
    System.out.printf("%s diperkuat Arena! (+%d Atk, +%d Def)\n", p.getName(), bonusAtk, bonusDef);
  }

  public void giveAtkBuff(Pokemon p){
    p.setAtk(p.getAtk() + bonusAtk);
  } 

  public void giveDefBuff(Pokemon p){
    p.setAtk(p.getDef() + bonusDef);
  } 

  public void removeAtkBuff(Pokemon p){
    p.setAtk(p.getDef() - bonusAtk);
  } 

  public void removeDefBuff(Pokemon p){
    p.setAtk(p.getDef() - bonusDef);
  } 

  public void removeBuff(Pokemon p){
    removeAtkBuff(p);
    removeDefBuff(p);
  }
}
