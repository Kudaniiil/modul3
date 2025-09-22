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

    abstract String printData();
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
   public String printData() {
       return "Nama: " + this.nama + "\n Umur: " + this.umur + "\n tahun" + "\n Makanan: " + this.makanan + "\n Jenis Kelamin: " + this.gender
        + "\n Status: " + this.status +
        "\n Apakah Hewan ini masih Hidup?: " + this.isAlive();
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
   public String printData() {
       return "Nama: " + this.nama + "\n Umur: " + this.umur + "\n tahun" + "\n Makanan: " + this.makanan + "\n Jenis Kelamin: " + this.gender
        + "\n Status: " + this.status +
        "\n Apakah Hewan ini masih Hidup?: " + this.isAlive();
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
   public String printData() {
       return "Nama: " + this.nama + "\n Umur: " + this.umur + "\n tahun" + "\n Makanan: " + this.makanan + "\n Jenis Kelamin: " + this.gender
        + "\n Status: " + this.status +
        "\n Apakah Hewan ini masih Hidup?: " + this.isAlive();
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
   public String printData() {
       return "Nama: " + this.nama + "\n Umur: " + this.umur + "\n tahun" + "\n Makanan: " + this.makanan + "\n Jenis Kelamin: " + this.gender
        + "\n Status: " + this.status +
        "\n Apakah Hewan ini masih Hidup?: " + this.isAlive();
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
        System.out.println(kucing.printData());
        kucing.printSuara();
        kucing.isMove();
        System.out.println();

        System.out.println("Informasi Anjing");
        System.out.println(anjing.printData());
        anjing.printSuara();
        anjing.isMove();
        System.out.println();

        System.out.println("Informasi Kuda");
        System.out.println(kuda.printData());
        kuda.printSuara();
        kuda.isMove();
        System.out.println();

        System.out.println("Informasi Bebek");
        System.out.println(bebek.printData());
        bebek.printSuara();
        bebek.isMove();
        System.out.println();
    }
}
