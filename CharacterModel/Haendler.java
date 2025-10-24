package CharacterModel;

import java.util.Scanner;

public class Haendler extends BaseCharacter {
    Scanner scanner = new Scanner(System.in);
    public Haendler(String name){
        super(name);
    }
    public void spezial(){

    }
    public void handeln (Player held){
        while(true) {
            System.out.println();
            System.out.println("Wollen Sie:");
            System.out.println("(1)Rüstung kaufen ");
            System.out.println("(2)zurück");
            String chois = scanner.nextLine();// ein eingegebener String gibt ein fehler aus
            switch(chois){
                case "1":
                    buyArmor(held);// ausgabe überarbeiten
                    return;
                case "2":
                    return;
                default:
                    System.out.println("Keine gültige Eingabe");
            }
        }
    }
    public void buyArmor(Player held){
        while(held.goldAusgeben(30))held.armorGeben(1);
    }
}
