import CharacterModel.Haendler;
import CharacterModel.Monster;
import CharacterModel.Player;
import Engine.CombatEngine;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner scanner = new Scanner(System.in);
    int stufe = 0;
    System.out.println("Bitte geben sie ihren Namen ein:");
    String name = scanner.nextLine();
    Player held = new Player(name);
    Haendler armor = new Haendler("händler");

    CombatEngine combat = new CombatEngine();
    while(combat.kaempfe(held,Monster.zufallMonster(stufe),stufe)){
        stufe++;
        held.levelUp();
        armor.handeln(held);
        System.out.println("Wollen sie weiter machen:");
        String out = scanner.nextLine();
        if(out.equals("nein") || out.equals("Nein")){
            break;
        }
    }
    Monster.zufallMonster(stufe).spezial();
    System.out.println(held.getName()+" hat "+stufe+" tage überlebt");
}