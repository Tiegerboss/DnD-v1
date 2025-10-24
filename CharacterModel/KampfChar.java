package CharacterModel;

import Dice.Dice;

public class KampfChar extends BaseCharacter implements Kampfbar{
    public int hpnow;
    public int hpmax;
    public int armor;
    public int dmgBonus;
    public int dmgDiceCount;
    public int dmgDiceSides;

    public KampfChar(String name , int hp , int armor, int dmgBonus , int dmgDiceCount , int dmgDiceSides){
        super(name);
        this.hpnow =  hp ;
        this.hpmax =  hp ;
        this.armor = armor;
        this.dmgBonus =  dmgBonus ;
        this.dmgDiceCount =  dmgDiceCount ;
        this.dmgDiceSides =  dmgDiceSides ;
    }
@Override
    public int fuehreAngriffAus(KampfChar ziel){
        int zahl = Dice.roll( this.dmgDiceSides);
        if(this.dmgBonus+zahl >= ziel.armor){
            int schaden = (this.dmgBonus+zahl)-ziel.armor;
            if(zahl == this.dmgDiceSides){
                schaden *= 2;
            }
            ziel.erleideSchaden(schaden);
            return schaden;
        }
        return 0; //verfehlt
    }
    @Override
    public void erleideSchaden(int schaden){
        this.hpnow -= schaden;
    }
    @Override
    public void heilen(int heilen){
        if(this.hpnow+heilen > this.hpmax){
            this.hpnow = this.hpmax;
            return;
        }
        this.hpnow += heilen;
    }
    @Override
    public int getHpnow() {
        return hpnow;
    }
    @Override
    public boolean istLebendig(){
        if (this.hpnow <= 0){
            return false;
        }
        return true;
    }
    public void revive(){
        this.hpnow = this.hpmax;
    }

    public void spezial(){

    }
    @Override
    public String toString(){
        return this.name+" (HP:"+this.hpnow+"/"+this.hpmax+", AC:"+this.armor +")";
    }
}
