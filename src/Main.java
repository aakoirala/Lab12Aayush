import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Merchant mira = new Merchant("Mira", 4, "Health Potions");
        Merchant grub = new Merchant("Grub", -2, "Rusty Keys");

        //GameCharacter and Merchant
        System.out.println(mira.getName());
        System.out.println(mira.getLevel());
        System.out.println(grub.getLevel());
        System.out.println(mira.getRole());
        System.out.println(mira.attack(5));
        System.out.println(mira.attack(0));
        System.out.println(mira.attack(15));
        System.out.println(mira);

        GameCharacter g = mira;
        //System.out.println(g.getItem());
        System.out.println();

        //Hero
        Hero aria = new Hero("Aria", 5, "Warrior", 1);
        Hero zed = new Hero("Zed", 3, "Mage", 2);
        Hero bo = new Hero("Bo", 2, "Ninja", 3);

        System.out.println(aria.getHeroId());
        System.out.println(zed.getHeroId());
        System.out.println(bo.getHeroClass());
        System.out.println(zed.getRole());
        System.out.println(aria.attack(5));
        System.out.println(aria.attack(-3));
        System.out.println(aria);
        System.out.println(bo);
        System.out.println();

        //Champion
        Champion kai = new Champion("Kai", 9, "Mage", 4, "Meteor Storm");
        Champion rook = new Champion("Rook", 8, "Paladin", 5, "Shield Slam");

        System.out.println(kai.getHeroId());
        System.out.println(rook.getHeroClass());
        System.out.println(kai.getRole());
        System.out.println(kai.attack(5));
        System.out.println(kai.attack(99));
        System.out.println(kai.useSpecial());
        System.out.println(kai);
        System.out.println(rook);
        System.out.println();

        //Party
        ArrayList<Hero> heroes = new ArrayList<Hero>();
        heroes.add(aria);
        heroes.add(zed);
        heroes.add(kai);
        heroes.add(rook);

        ArrayList<Merchant> merchants = new ArrayList<Merchant>();
        merchants.add(mira);

        Party party = new Party(heroes, merchants);

        System.out.print(party.getWarriors());
        System.out.print(party.getMages());
        System.out.println(party.totalAttack(5));
        System.out.print(party.useSpecials());
        System.out.print(party);
        ArrayList<GameCharacter> everyone =
                new ArrayList<GameCharacter>();
        everyone.add(mira);
        everyone.add(aria);
        everyone.add(kai);
        for (GameCharacter c : everyone) {
            System.out.println(c.getName()
                    + " the " + c.getRole()
                    + " attacks for "
                    + c.attack(5));
        }
    }
}
