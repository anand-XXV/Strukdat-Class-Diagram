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