public class RPGCharacter{
    private String name;
    private int level;
    private double hp;
    private int mana;
    private  double maxHp;
    private int maxMana;
    private double runSpeed;
    private  double baseRunSpeed;

    private Shield equipedShield;
    private Sword equipedSword;

    RPGCharacter(String name){
        this.name = name;
        level = 1;
        hp = 100;
        maxHp = 100;
        maxMana = 100;
        mana = 100;
        baseRunSpeed = 3;
        runSpeed = baseRunSpeed;
    }

    void show(){
        IO.println("***********************************");
        IO.println("Show stats:");
        IO.println("Name: " + name);
        IO.println("Level: " + level);
        IO.println("hp: " + hp + "/" + maxHp);
        IO.println("mana: " + mana + "/" + maxMana);
        IO.println("runSpeed: " + runSpeed);
        if(equipedSword != null) IO.println("sword: level " + equipedSword.getLevel() + " damage " + equipedSword.getDamage());
        if(equipedShield != null) IO.println("shield: level " + equipedShield.getLevel() + " defense " + equipedShield.getDefense());
        IO.println("***********************************");
    }

    void equipShield(Shield s){
        equipedShield = s;
        updateRunSpeed();
        IO.println(name + " has equipped Shield(level " + s.getLevel() + ")");
    }

    void equipSword(Sword s){
        equipedSword = s;
        updateRunSpeed();
        IO.println(name + " has equipped Sword(level " + s.getLevel() + ")");
    }

    public void upgradeSword() {
        if (equipedSword == null) {
            IO.println(name + " has no sword equipped");
            return;
        }
        equipedSword.levelUp();
        updateRunSpeed();
    }

    public void upgradeShield() {
        if (equipedShield == null) {
            IO.println(name + " has no shield equipped");
            return;
        }
        equipedShield.levelUp();
        updateRunSpeed();
    }

    private void updateRunSpeed() {
        double speed = baseRunSpeed;
        if (equipedSword != null) {
            speed -= baseRunSpeed * (0.1 + 0.04 * equipedSword.getLevel());
        }
        if (equipedShield != null) {
            speed -= baseRunSpeed * (0.1 + 0.08 * equipedShield.getLevel());
        }
        runSpeed = Math.max(0, speed);
    }

    void useSpell() {
        if (mana < 5) {
            IO.println(name + " doesn't have enough mana");
            return;
        }
        if (hp >= maxHp) {
            IO.println(name + " is already at full HP.");
            return;
        }
        hp = Math.min(hp + 10, maxHp);
        mana -= 5;
        IO.println(name + " restored hp: " + hp + "/" + maxHp);
    }

    void levelUp(){
        level++;
        maxHp = 100+10*level;
        maxMana = 100+2*level;
        hp = maxHp;
        mana = maxMana;
    }

    void died(){
        hp = maxHp;
        mana = maxMana;
        baseRunSpeed = 3;
        runSpeed = baseRunSpeed;
        equipedShield = null;
        equipedSword = null;
    }

    void attack(RPGCharacter x){
        if (equipedSword == null) {
            IO.println(name + " has no sword :(");
            return;
        }

        IO.println(name + " is attacking " + x.name + "!");
        if(x.equipedShield != null) x.hp-= Math.max(0, equipedSword.getDamage() - x.equipedShield.getDefense());
        else x.hp -= equipedSword.getDamage();

        IO.println(x.name + " hp: " + x.hp);
        if(x.hp<=0){
            x.died();
            this.levelUp();
            IO.println(x.name + " was slain by " + name);
            IO.println(name + " has leveled up to " + level);
        }
    }
}


class Shield{
    private int level;
    private double defense;
    Shield(){
        level = 1;
        defense = 10;
    }

    public void levelUp(){
        level++;
        defense *= (1+ 0.1*level);
        IO.println("Shield level UP(" + level +")");
    }

    public int getLevel(){
        return level;
    }

    public double getDefense(){
        return defense;
    }
}


class Sword{
    private int level;
    private double damage;
    Sword(){
        level = 1;
        damage = 20;
    }

    public void levelUp(){
        level++;
        damage *= (1+ 0.1*level);
        IO.println("Sword level UP(" + level +")");
    }

    public int getLevel(){
        return level;
    }

    public double getDamage() {
        return damage;
    }
}