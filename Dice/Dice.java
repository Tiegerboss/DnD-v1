package Dice;

import java.util.Random;

public class Dice {

    private static final Random randomNumber = new Random();

    public static int rollMultiple(int diceAmount ,int sides) {
        int summ = 0; // zahl zum zwischen speichern
        for (int i = 1; i <= diceAmount; i++){ // schleife um die gewünschte
            summ += roll(sides);               // würfelanzahl zu erreichen
        }
        return summ; //aufaddierte wurf ergebnisse werden zurückgegeben
    }

    public static int roll(int sides) {
        return randomNumber.nextInt(sides) + 1;
        /*zufallszahl zwischen 0 und anzahl seiten, +1 um den gewünschten
        zahlenbereich zu erziehlen
         */
    }

}