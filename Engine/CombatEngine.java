package Engine;


import CharacterModel.Monster;
import CharacterModel.Player;
import java.util.Scanner;
import Dice.Dice;

public class CombatEngine {
    Scanner scanner = new Scanner(System.in);
    /*
    Aufgabe der Klasse: Die Klasse soll für den kampf an sich zuständig sein,
    wo Held und Monster abwechselnd am zug sind bis einerTod ist.
     */
    public boolean kaempfe(Player held,Monster monster,int stufe){
        /*
        der Spieler und dass Monster kämpfen hier abwechselnd
         */
        boolean istSpielerDrann  = Dice.roll(20) >= Dice.roll(20);
        int difficulty = monster.getDifficulty();
        int i = 0;
        while(i < stufe){
            while (held.istLebendig() && monster.istLebendig()) {
                System.out.println(held.toString());
                System.out.println(monster.toString());
                if (istSpielerDrann) {
                    spielerZug(held, monster);
                } else {
                    monsterZug(held, monster);
                }
                istSpielerDrann = !istSpielerDrann;
            }
            if (held.istLebendig()) {
                held.goldGeben(monster.getGoldWert());
                held.expGeben(monster.getXpWert());
                i += difficulty;
                monster.revive();
                if (Dice.roll(20) > 10) {
                    held.heilTrankGeben();
                    System.out.println();
                    System.out.println("Du hast einen Heiltrank bekommen");
                }
                System.out.println();
                System.out.println("Du hast ein Monster besiegt");
                System.out.println();
            }
        }
        if (held.istLebendig()) {
            if(i != 0){
                System.out.println();
                System.out.println("Du hast den kampf gewonnen");
            }
            return true;
        }

        System.out.println();
        System.out.println(monster.getHpnow()+"HP hatte das monster noch");
        return false;
    }
    public void spielerZug(Player held,Monster monster){
        /*
        Spieler kann entscheiden zwischen heilen(BaseChar),
         standard angriff und schwerer angriff
         */
        while(true){
            System.out.println();
            System.out.println("Wollen Sie:");
            System.out.println("(1)Leichten angriff ausführen ");
            System.out.println("(2)Schweren angriff ausführen");
            System.out.println("(3)Heiltrank Benutzen");
            String chois = scanner.nextLine();// ein eingegebener String gibt ein fehler aus
                switch(chois){
                    case "1":
                        fuehreStandardangriffAus(held,monster);// ausgabe überarbeiten
                        return;
                    case "2":
                        fuehreRisikoSchlagAus(held,monster);
                        return;
                    case "3":
                        held.heilTrankBenutzen();
                        return;
                    default:
                        System.out.println("Keine gültige Eingabe");
            }
        }



    }
    public void fuehreStandardangriffAus(Player held,Monster monster) {
        /*
        Hier kann der Angriff aus BaseCharacter genutzt werden
         */
        int schaden = held.fuehreAngriffAus(monster);
        System.out.println();
        System.out.println("Du hast "+schaden+" schaden gemacht");
    }
    public void fuehreRisikoSchlagAus (Player held,Monster monster) {
        /*
        hier wird gewürfelt und dann entscheiden,
        wenn 20 gewürfelt wird angriff x3,
        wenn zwischen 5 und 19 gewürfelt wird angriff x2,
        wenn unter 5 gewürfelt wird kann gegner 1 angriff ausführen
         */
        int number = Dice.roll(20);
        int schaden = 0;
        if (number >= 1 && number <= 3) {
            schaden = monster.fuehreAngriffAus(held);
            System.out.println();
            System.out.println("Du hast "+schaden+" schaden bekommen");
        } else if (number >= 4 && number <= 19) {
            for (int i = 0; i < 2; i++) {
                schaden += held.fuehreAngriffAus(monster);
            }
            System.out.println();
            System.out.println("Du hast "+schaden+" schaden gemacht");
        } else {
            for (int i = 0; i < 3; i++) {
                if(!monster.istLebendig()){
                     return;// nicht auf tote monster schlagen
                }
                schaden += held.fuehreAngriffAus(monster);

            }
            System.out.println();
            System.out.println("Du hast "+schaden+" schaden gemacht");
        }
    }
    public void monsterZug(Player held,Monster monster){
        /*
        Monster greift mit einem StandardAngriff an
         */
        int schaden = monster.fuehreAngriffAus(held);
        System.out.println();
        System.out.println("Du hast "+schaden+" schaden bekommen");
    }
    public CombatEngine(){
    }
}