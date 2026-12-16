public class GameCharacter {
    private String name;
    private int level;

    public GameCharacter(String name, int level) {
        this.name = name;
        if (level < 1) {
            this.level = 1;
        } else {
            this.level = level;
        }
    }

    public int getLevel() {
        return level;
    }

    public String getName() {
        return name;
    }

    public int attack(int power) {
        if (power < 1) {
            power = 1;
        }

        if (power > 10) {
            power = 10;
        }
        return power * 2;
    }

    public String getRole() {
        return "Adventurer";
    }

    @Override
    public String toString() {
        return name + " (Lv: " + level + ") - " + getRole();
    }
}
