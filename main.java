
public static void main(String[] args){
    RPGCharacter a = new RPGCharacter("A");
    RPGCharacter b = new RPGCharacter("B");

    a.equipShield(new Shield());
    a.equipSword(new Sword());

    b.equipSword(new Sword());

    a.show();
    b.show();
    a.attack(b);
    b.attack(a);
    a.useSpell();
    a.attack(b);
    a.attack(b);
    a.attack(b);
    a.attack(b);

    b.show();

    a.show();
    a.upgradeShield();
    a.upgradeSword();
    a.show();

}