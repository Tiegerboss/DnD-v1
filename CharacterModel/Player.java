package CharacterModel;

import Dice.Dice;

public class Player extends KampfChar{
    public Player (String name)
    {
        super(name, 50, 1, 1, 1, 20);
        //super ruft den Konstruktor der Oberklasse auf. Macht java automatisch, wenn nichts da steht

    }

    public int exp = 0;
    public int level = 1;
    public int heiltraenke = 1;
    public int gold = 0;

    public boolean hatHeiltrank(){ //hat der Spieler noch heilränke?
        return heiltraenke > 0;
    }

    public void heilTrankBenutzen (){
        if(this.hatHeiltrank()){ // wenn der Spieler einen heiltrank hat
            int num = Dice.rollMultiple(2,10); // zufällige heilung
            this.heilen(num); // heilung aus BaseChar genutzt
            heiltraenke--; // heiltrank wurde verbraucht
            System.out.println("Du hast "+num+" HP regeneriert");
        }
    }

    public void heilTrankGeben(){
        heiltraenke++;
    }

    public void expGeben(int ep){
        exp += ep; //Um dem Spieler auch ohne einen kampf exp zu geben
    }

    public void goldGeben(int golde){
        gold += golde; //Um dem Spieler auch ohne einen kampf gold zu geben
    }

    public boolean goldAusgeben(int golde){
        if(golde>gold){
            System.out.println("Nicht genug Gold");
            return false;
        }
        gold -= golde; //damit der Spieler auch geld ausgeben kann
        System.out.println("Sie haben Armor gekauft");
        return true;
    }

    public void armorGeben(int ap){
        armor += ap; //Um dem Spieler auch ohne einen kampf exp zu geben
    }

    public void levelUp(){
        while(exp >= level*7){ //solange der spieler genug exp hat
            exp -= level*7; // die benötigten exp fürs level wird abgezogen
            level++; //level steigt
            hpmax += 6; //max leben erhöht vielleicht to do
            hpnow = hpmax; //leben werden zurück auf max gesetzt
            dmgBonus++;//der spieler macht mehr damage
            System.out.println("Du hast Level "+level+" erreicht");
        }
    }

    @Override
    public void spezial() {
        System.out.println("Heldenschrei!!!");
    }

    @Override
    public String toString() { //mit super wird der string an dem BaseChar String angesetzt
        return super.toString()+"(EXP: "+exp+"/"+(level*10)+" Level: "+level+" Tränke: "+heiltraenke+" Gold: "+gold;
    }
}