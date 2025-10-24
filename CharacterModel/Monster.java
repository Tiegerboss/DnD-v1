package CharacterModel;

public class Monster extends KampfChar{

    public int xpWert;
    public int goldWert;
    public int difficulty;

    public Monster (String name, int hp, int ac, int dmgBonus, int dmgDiceCount ,int xpWert,int goldWert,int difficulty){
        super(name, hp, ac, dmgBonus, dmgDiceCount, 20);
        this.xpWert = xpWert;
        this.goldWert = goldWert;
        this.difficulty = difficulty;
    }

    @Override
    public void spezial() {
        System.out.println("Kampfschrei!!");
    }

    //public static ArrayList<Monster> monsterList =new ArrayList<>();

    public int getDifficulty() {
        return difficulty;
    }

    public int getXpWert() {
        return xpWert;
    }
    public int getGoldWert() {
        return goldWert;
    }

    public static Monster zufallMonster(int stufe){
        Monster[] monster = {new Goblin(),new Troll(),new Dragon()};
        return monster[Math.round(stufe/10)];
    }
}