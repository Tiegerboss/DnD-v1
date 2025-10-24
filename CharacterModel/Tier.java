package CharacterModel;

import java.util.ArrayList;

public class Tier {

    public String name;
    private String farbe;
    private int anzahlBeine;
    private int gewicht;
    private int anzahlFreunde;
    public ArrayList<Tier> freunde =new ArrayList<Tier>();



    public String getName(){
        return name;
    }
    public String getFarbe(){
        return farbe;
    }
    public int getBeine(){
        return anzahlBeine;
    }
    public int getFreundschaft()
    {
        return anzahlFreunde;
    }
    public void feudschaftSchließen(Tier freund ){
        // Ausgabe der Anzahl der Freunde von dem aufrufenden Tier und dem Tier name_eins aus dem Parameter
        // Ausgabe der Freunde von name_eins bzw Tier.


                if(this.freunde.contains(freund)){  // Ist Tier schon in der Freunde Arraylist?
                    System.out.println(this.name+" und "+freund.name+" sind schon miteinander befreundet");
                    return; //return um Methode abzubrechen
                }
                if(this == freund){ // Nur Tier und ein anderes Tier sollen miteinander befreundet sein können
                    System.out.println("Tier kann nicht mit sich selbst befreundet sein");
                    return; // Abbruch der Methode
                }
                this.freunde.add(freund); // Fügt mitgegebenes Tier in die Freund list ein
                freund.freunde.add(this); // Fügt das Tier in die freundes liste des mitgegebenen Tieres ein
                System.out.println(this.name + " und " + freund.name + " sind freunde geworden! " + "(" +
                                 this.name + ":" + this.getFreundschaft() + ")" + "( | " +
                                 freund.name + ":" + freund.getFreundschaft() + ")");


    }
    public int addieren (int zahleins , int zahlzwei){
        return zahleins+zahlzwei;
    }



    public Tier(String name,String farbe, int anzahlBeine, int gewicht, int anzahlFreunde) {
        this.name = name;
        this.farbe = farbe;
        this.anzahlBeine = anzahlBeine;
        this.gewicht = gewicht;
        this.anzahlFreunde = anzahlFreunde;
    }
}
