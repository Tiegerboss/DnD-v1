package CharacterModel;

public interface Kampfbar{
    public int fuehreAngriffAus(KampfChar ziel);
    public void erleideSchaden(int schaden);
    public void heilen(int heilen);
    public int getHpnow();
    public boolean istLebendig();
}
