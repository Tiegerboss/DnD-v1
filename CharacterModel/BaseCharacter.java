package CharacterModel;

public abstract class BaseCharacter {
    public String name;

    public BaseCharacter (String name){
        this.name =  name ;
    }
    public abstract void spezial();

    public String getName (){
        return name;
    }
    @Override
    public String toString() {
        return this.name;
    }
}
