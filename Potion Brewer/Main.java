import java.util.*;

class Potion {
  private int powerLevel, toxicity, crystalCount;

  Potion(){
    powerLevel = 0;
    toxicity = 0;
    crystalCount = 0;
  }

  public int getPowerLevel(){ return powerLevel; }
  public int getToxicity(){ return toxicity; }

  private void setPowerLevel(int pl){
    powerLevel = pl;
    if(powerLevel > 100) powerLevel = 100;
    if(powerLevel < 0) powerLevel = 0;
  }

  private void setToxicity(int t){
    toxicity = t;
    if(toxicity > 100) toxicity = 100;
    if(toxicity < 0) toxicity = 0;
  }

  public void checkSafety(){
    if(toxicity > 80) setPowerLevel(powerLevel / 2);
  }

  public void addHerb(){
    setPowerLevel(powerLevel + 5);
    setToxicity(toxicity + 1);
  }

  public void addCrystal(){
    setPowerLevel(powerLevel + 10);
    setToxicity(toxicity + 3);
    crystalCount++;
    if(crystalCount % 3 == 0){
      setPowerLevel(powerLevel + 5);
      setToxicity(toxicity + 2);
    } 
  }

  public void purify(){
    setToxicity(toxicity - 5);
  }

  public void catalyze(){
    setPowerLevel(powerLevel + 20);
    setToxicity(toxicity + 10);
  }

  public void distill(){
    setPowerLevel(powerLevel - 10);
    setToxicity(toxicity - 10);
  }
}

public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    Potion pot = new Potion();

    int n = sc.nextInt();
    while(n > 0){
      String instruction = sc.next();
      switch(instruction){
        case "addHerb": pot.addHerb(); break;
        case "addCrystal": pot.addCrystal(); break;
        case "purify": pot.purify(); break;
        case "catalyze": pot.catalyze(); break;
        case "distill": pot.distill(); break;
      }
      n--;
    }

    pot.checkSafety();

    System.out.println("Final Power: " + pot.getPowerLevel());
    System.out.println("Final Toxicity: " + pot.getToxicity());

    sc.close();
  }
}
