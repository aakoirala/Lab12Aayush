import java.util.ArrayList;

public class Party {
    private ArrayList<Hero> heroes;
    private ArrayList<Merchant> merchants;

    public Party(ArrayList<Hero> heros, ArrayList<Merchant> merchants) {
        this.heroes = heros;
        this.merchants = merchants;
    }

    public String getWarriors() {
        String result = "";
        for (Hero h : heroes) {
            if ("Warrior".equalsIgnoreCase(h.getHeroClass())) {
                result = result + h.toString() + "\n";
            }
        }
        return result;
    }

    public String getMages() {
        String result = "";
        for (Hero h : heroes) {
            if ("Mage".equalsIgnoreCase(h.getHeroClass())) {
                result = result + h.toString() + "\n";
            }
        }
        return result;
    }

    public int totalAttack(int power) {
        int total = 0;
        for (Hero h : heroes) {
            total = total + h.attack(power);
        }
        return total;
    }

    public String useSpecials() {
        String result = "";
        for (Hero h : heroes) {
            result = result + h.useSpecial() + "\n";
        }
        return result;
    }

    @Override
    public String toString() {
        String result = "HEROES\n";
        for (Hero h : heroes) {
            result = result + h.toString() + "\n";
        }
        result = result + "MERCHANTS\n";
        for (Merchant m : merchants) {
            result = result + m.toString() + "\n";
        }
        return result;
    }
}
