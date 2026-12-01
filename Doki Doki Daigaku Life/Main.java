import java.util.* ;

class Karakter {
  private int affection, stress, energy, money, giftCount;

  Karakter(){
    affection = 0;
    stress = 0;
    energy = 100;
    money = 50;
    giftCount = 0;
  }

  public int getAffection(){ return affection; }
  public int getStress(){ return stress; }
  public int getEnergy(){ return energy; }
  public int getMoney(){ return money; }
  public int getGiftCount(){ return giftCount; }

  public void setAffection(int x){
    if(x > 100) x = 100;
    if(x < 0) x = 0;
    affection = x;
  }

  public void setStress(int x){
    if(x > 100) x = 100;
    if(x < 0) x = 0;
    stress = x;
  }

  public void setEnergy(int x){
    if(x > 100) x = 100;
    if(x < 0) x = 0;
    energy = x;
  }

  public void setMoney(int x){
    if(x < 0) x = 0;
    money = x;
  }

  public void work(){
    setEnergy(energy - 10);
    setMoney(money + 20);
    if(energy >= 10) setStress(stress + 2);
  }

  public void date(){
    setEnergy(energy - 15);
    setAffection(affection + 20);
    if(energy >= 15) setStress(stress + 15);
  }

  public void apologize(){
    setEnergy(energy - 5);
    setStress(stress - 10);
    if(energy >= 5) setAffection(affection + 1);
  }

  public void sleep(){
    setEnergy(energy + 50);
    setStress(stress - 2);
  }

  public void gift(String type){
    switch(type){
      case "small": {
        if(money < 10) break;
        setMoney(money - 10);
        setAffection(affection + 5);
        break;
      }
      case "medium": {
        if(money < 30) break;
        setMoney(money - 30);
        setAffection(affection + 15);
        break;
      }
      case "premium": {
        if(money < 60) break;
        setMoney(money - 60);
        setAffection(affection + 30);
        break;
      }
    }

    setStress(stress + 2);
    setEnergy(energy - 5);
    giftCount++;

    if(giftCount % 3 == 0){
      setAffection(affection + 10);
      setStress(stress - 10);
    }
  }

  public void checkBreakdown(){
    if(stress >= 85) setAffection(affection / 2);
  }
}

public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();

    Karakter k = new Karakter();

    while(n > 0){
      String instruction = sc.next();
      switch(instruction){
        case "work": k.work(); break;
        case "date": k.date(); break;
        case "apologize": k.apologize(); break;
        case "sleep": k.sleep(); break;
        case "gift": {
          String type = sc.next();
          k.gift(type);
          break;
        } 
      }
      n--;
    }

    k.checkBreakdown();
    String ending;
    if(k.getAffection() < 50) ending = "Forever Single Ending";
    else if(k.getAffection() < 85) ending = "Close Friends Ending";
    else ending = "True Romance Ending";

    System.out.println("Final Affection: " + k.getAffection());
    System.out.println("Final Stress: " + k.getStress());
    System.out.println("Final Money: " + k.getMoney());
    System.out.println("Final Energy: " + k.getEnergy());
    System.out.println("Ending: " + ending);

    sc.close();
  }
}
