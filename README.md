# Strukdat-Class-Diagram
Tugas 2

## Deskripsi Kasus
Program ini dibuat untuk mensimulasikan sistem sederhana pada rental PlayStation. Dalam kehidupan sehari-hari, pencatatan pemain dan perhitungan biaya sering masih dilakukan secara manual. Hal ini bisa menyebabkan kesalahan perhitungan atau data yang tidak rapi.

Melalui program ini, pengguna dapat memasukkan data pemain, memilih jenis konsol (PS4 atau PS5), serta durasi bermain. Sistem kemudian secara otomatis menghitung total biaya berdasarkan lama bermain dan harga per jam dari konsol yang dipilih.

## Class Diagram (Mermaid.ai)
<img width="438" height="1111" alt="image" src="https://github.com/user-attachments/assets/b1b989e3-60c8-459c-b9ff-ba27af5a6dbd" />

## Kode program Java
```java
import java.util.ArrayList;
import java.util.Scanner;

class Console{
    private String consoleID;
    private String type;
    private int PPH;

    public Console(String id, String type, int price){
        this.consoleID = id;
        this.type = type;
        this.PPH = price;
    }

    public int getPPH(){
        return PPH;
    }

    public String getType(){
        return type;
    }
}

class Rent{
    private String rentID;
    private int duration;
    private Console console;

    public Rent(String id, int duration, Console console){
        this.rentID = id;
        this.duration = duration;
        this.console = console;
    }

    public int totalPrice(){
        return duration * console.getPPH();
    }

    public int getDuration(){
        return duration;
    }

    public Console getConsole(){
        return console;
    }
}

class Player{
    private String playerID;
    private String name;
    private Rent rent;

    public Player(String id, String name, Rent rent){
        this.playerID = id;
        this.name = name;
        this.rent = rent;
    }

    public void showData(){
        System.out.println("Nama: " + name);
        System.out.println("Durasi bermain: " + rent.getDuration());
        System.out.println("Konsol: " + rent.getConsole().getType());
        System.out.println("Total biaya: " + rent.totalPrice());
        System.out.println("===================");
    }
}

class PSRent{
    private ArrayList<Player> playerList = new ArrayList<>();

    public void addPlayer(Player p){
        playerList.add(p);
    }

    public void showAll(){
        for (Player p : playerList){
            p.showData();
        }
    }
}

public class Main{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        PSRent psRent = new PSRent();
        
        int total;
        System.out.println("Masukkan jumlah pemain: ");
        total = input.nextInt();
        input.nextLine();

        for (int i = 0; i < total; i++){
            System.out.println("\nPemain ke-" + (i + 1));

            System.out.println("Nama: ");
            String name = input.nextLine();

            System.out.println("Durasi bermain: ");
            int duration = input.nextInt();
            input.nextLine();

            System.out.println("Pilih konsol (PS4/PS5): ");
            String type = input.nextLine();

            int price;
            if (type.equalsIgnoreCase("PS5")){
                price = 10000;
            } else{
                price = 7000;
            }

            Console c = new Console("C" + i, type, price);
            Rent r = new Rent("R" + i, duration, c);
            Player p = new Player("P" + i, name, r);

            psRent.addPlayer(p);
        }

        System.out.println("\n--Data Pemain--");
        psRent.showAll();

        input.close();
    }
}
```

## Screenshot Output
<img width="223" height="656" alt="image" src="https://github.com/user-attachments/assets/2bdfd989-83b0-43d7-9466-b2c4ff816480" />

## Penjelasan prinsip-prinsip OOP apa saja yang diterapkan
Program ini menerapkan beberapa konsep dasar Object-Oriented Programming (OOP), yaitu:
- Encapsulation: Data pada setiap class seperti Console, Rent, dan Player disimpan dalam atribut private, sehingga tidak bisa diakses langsung dari luar. Akses hanya melalui method (getter).
- Abstraction: Proses perhitungan biaya disembunyikan di dalam method totalPrice(), sehingga pengguna tidak perlu tahu bagaimana perhitungannya dilakukan.
- Object dan Class: Program menggunakan beberapa class seperti Console, Rent, Player, dan PSRent sebagai blueprint, lalu dibuat objek-objek dari class tersebut saat program dijalankan.
- Relasi antar objek: Terdapat hubungan antar class, seperti Player memiliki Rent, dan Rent menggunakan Console, sehingga mencerminkan sistem yang lebih realistis.

## Penjelasan keunikan yang membedakan dengan individu lain
Keunikan dari program ini adalah adanya pemisahan struktur yang cukup jelas antara pemain, proses rental, dan jenis konsol. Program ini mempertimbangkan perbedaan harga berdasarkan tipe konsol yang dipilih (PS4 dan PS5).

Program ini dibuat sesuai dengan kondisi nyata, di mana setiap pemain memiliki data rental masing-masing yang terhubung dengan konsol tertentu. Struktur ini membuat program lebih rapi dan mudah untuk dikembangkan lebih lanjut, misalnya dengan menambahkan fitur diskon atau sistem member.
