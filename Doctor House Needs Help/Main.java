import java.util.Scanner;

// =========================================================
// SOAL: DOCTOR HOUSE NEED HELP!
// Algoritma: Bubble Sort pada Array of Objects
// Konsep: OOP, Encapsulation, Class & Object
// =========================================================

// =========================================================
// BAGIAN 1: CLASS PATIENT (DATA STRUKTUR)
// =========================================================
class Patient {

  private int id;
  private String name;
  private int age;
  private int priority;

  Patient(int id, String name, int age, int priority){
    this.id = id;
    this.name = name;
    this.age = age;
    this.priority = priority;
  }

  public int getId(){ return id; }
  public String getName(){ return name; }
  public int getAge(){ return age; }
  public int getPriority(){ return priority; }
}

// =========================================================
// BAGIAN 2: CLASS HOSPITAL (LOGIKA UTAMA)
// =========================================================
class Hospital {

  Patient[] patients;
  int count;

  public Hospital(int capacity) {
    patients = new Patient[capacity];
    count = 0;
  }

  public void addPatient(Patient p) {
    if(count < patients.length){
      patients[count] = p;
      count++;
    }
  }

  private int compare(Patient a, Patient b, int criteria) {
    switch(criteria){
      case 1: {
        if(a.getId() > b.getId()) return 1;
        else if(a.getId() < b.getId()) return -1;
        else return 0;
      } 
      case 2: {
        if(a.getAge() > b.getAge()) return 1;
        else if(a.getAge() < b.getAge()) return -1;
        else return 0;
      } 
      case 3: {
        if(a.getPriority() > b.getPriority()) return 1;
        else if(a.getPriority() < b.getPriority()) return -1;
        else return 0;
      } 
    }
    return 0;
  }

  public void sort(int criteria) {
  for (int i = 0; i < count - 1; i++) {
    for (int j = 0; j < count - i - 1; j++) {
      // Memanggil method compare yang sudah dibuat diatas.
      if (compare(patients[j], patients[j + 1], criteria) > 0) {
        Patient temp = patients[j];
        patients[j] = patients[j + 1];
        patients[j + 1] = temp;
      }
    }
  }
}

  public void printPatients() {
    for(int i = 0; i < count; ++i){
      Patient p = patients[i];
      System.out.printf("%d %s %d %d%n", p.getId(), p.getName(), p.getAge(), p.getPriority());
    }
  }
}

// =========================================================
// BAGIAN 3: PROGRAM UTAMA (MAIN CLASS)
// =========================================================
public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();
    int criteria = sc.nextInt();
    Hospital hospital = new Hospital(n);

    while(n > 0){
      int id = sc.nextInt();
      String name = sc.next();
      int age = sc.nextInt();
      int priority = sc.nextInt();
      hospital.addPatient(new Patient(id, name, age, priority));
      n--;
    }

    hospital.sort(criteria);
    hospital.printPatients();

    sc.close();
  }
}

// =========================================================
// CATATAN PENTING & LOGIKA SORTING:
// =========================================================
//
// 1. KRITERIA SORTING (Input kedua):
// - 1 = ID (Urutkan ID dari Kecil ke Besar / Ascending)
// - 2 = Age (Urutkan Umur dari Kecil ke Besar / Ascending)
// - 3 = Priority (Urutkan Prioritas dari Kecil ke Besar / Ascending)
//
// 2. PERBANDINGAN (COMPARE):
// - Pastikan variable yang dibandingkan SEJENIS.
//
// 3. FORMAT INPUT:
// Baris 1: N (Jumlah)
// Baris 2: Kriteria
// Baris 3-dst: ID Nama Umur Prioritas
//
// =========================================================
