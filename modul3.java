enum Status {
    DEAD, 
    ALIVE
}

enum Gender {
    FEMALE,
    MALE
}
 abstract class Hewan {
    String nama;
    int umur;
    String makanan;
    Gender gender;
    Status status;

    public Hewan(String nama, int umur, String makanan, Gender gender, Status status){
        this.nama = nama;
        this.umur = umur;
        this.makanan = makanan;
        this.gender = gender;
        this.status = status;
    }

    public void displayInfo() {
        System.out.println("Nama: " + this.nama);
        System.out.println("Umur: " + this.umur + " tahun");
        System.out.println("Makanan: " + this.makanan);
        System.out.println("Jenis Kelamin: " + this.gender);
        System.out.println("Status: " + this.status);
        System.out.println("Apakah Hewan ini masih Hidup?: " + this.isAlive());
    }

    public boolean isAlive(){
        if (this.status == Status.ALIVE) {
            return true;
        } else {
            return false;
        }
    }

    public abstract void isMove();

    public void printSuara(){
        System.out.println("Hewan bersuara....");
    }
}


class Kucing extends Hewan {

    public Kucing(String nama, int umur, String makanan, Gender gender, Status status){
        super(nama, umur, makanan, gender, status);
    }
   @Override
   public void printSuara(){
    System.out.println("Meow");
   }

   @Override
   public void isMove(){
    System.out.println("Bisa berlari sampai 48km/jam");
   }


   @Override
   public void displayInfo() {
        System.out.println("Nama: " + this.nama);
        System.out.println("Umur: " + this.umur + " tahun");
        System.out.println("Makanan: " + this.makanan);
        System.out.println("Jenis Kelamin: " + this.gender);
        System.out.println("Status: " + this.status);
        System.out.println("Apakah Hewan ini masih Hidup?: " + this.isAlive());
    }

}

class Anjing extends Hewan {

    public Anjing(String nama, int umur, String makanan, Gender gender, Status status){
        super(nama, umur, makanan, gender, status);
    }
   @Override
   public void printSuara(){
    System.out.println("Guukk");
   }

   @Override
   public void isMove(){
    System.out.println("Bisa berlari hingga kecepatan 32km/jam");
   }


   @Override
   public void displayInfo() {
        System.out.println("Nama: " + this.nama);
        System.out.println("Umur: " + this.umur + " tahun");
        System.out.println("Makanan: " + this.makanan);
        System.out.println("Jenis Kelamin: " + this.gender);
        System.out.println("Status: " + this.status);
        System.out.println("Apakah Hewan ini masih Hidup?: " + this.isAlive());
    }
}

class Bebek extends Hewan {

    public Bebek(String nama, int umur, String makanan, Gender gender, Status status){
        super(nama, umur, makanan, gender, status);
    }
   @Override
   public void printSuara(){
    System.out.println("Bwekbewkbewek");
   }

   @Override
   public void isMove(){
    System.out.println("Bisa terbang hingga kecepatan 88km/jam");
   }


   @Override
   public void displayInfo() {
        System.out.println("Nama: " + this.nama);
        System.out.println("Umur: " + this.umur + " tahun");
        System.out.println("Makanan: " + this.makanan);
        System.out.println("Jenis Kelamin: " + this.gender);
        System.out.println("Status: " + this.status);
        System.out.println("Apakah Hewan ini masih Hidup?: " + this.isAlive());
    }
}

class Kuda extends Hewan {
     
    public Kuda(String nama, int umur, String makanan, Gender gender, Status status){
        super(nama, umur, makanan, gender, status);
    }
   @Override
   public void printSuara(){
    System.out.println("rawr");
   }

   @Override
   public void isMove(){
    System.out.println("Bisa berlari hingga kecepatan 70km/jam");
   }


   @Override
   public void displayInfo() {
        System.out.println("Nama: " + this.nama);
        System.out.println("Umur: " + this.umur + " tahun");
        System.out.println("Makanan: " + this.makanan);
        System.out.println("Jenis Kelamin: " + this.gender);
        System.out.println("Status: " + this.status);
        System.out.println("Apakah Hewan ini masih Hidup?: " + this.isAlive());
    }
}

public class modul3 {

    public static void main(String[] args) {
        // Hewan hewan = new Hewan();
        Kucing kucing = new Kucing("Josh", 5,"Tuna" ,Gender.MALE, Status.ALIVE);
        Anjing anjing = new Anjing("Mercy", 3, "Tulang", Gender.MALE, Status.ALIVE);
        Kuda kuda = new Kuda("Pegasus", 7, "Rumput", Gender.MALE, Status.ALIVE);
        Bebek bebek = new Bebek("Kwek", 3, "Biji-bijian", Gender.MALE, Status.DEAD);

        System.out.println("Informasi Kucing");
        kucing.displayInfo();
        kucing.printSuara();
        kucing.isMove();
        System.out.println();

        System.out.println("Informasi Anjing");
        anjing.displayInfo();
        anjing.printSuara();
        anjing.isMove();
        System.out.println();

        System.out.println("Informasi Kuda");
        kuda.displayInfo();
        kuda.printSuara();
        kuda.isMove();
        System.out.println();

        System.out.println("Informasi Bebek");
        bebek.displayInfo();
        bebek.printSuara();
        bebek.isMove();
        System.out.println();
    }
}