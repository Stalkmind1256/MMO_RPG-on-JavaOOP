package RPG_Game;

public class Main {
    public static void main(String[] args) {
        
        Hero hero = new Hero("Артур", 100, 45);
        Monster monster = new Monster("Зомби", 170, 75);

        while(hero.health > 0 && monster.health > 0){
            hero.attack(monster);
            if(monster.health <= 0){
                System.out.println("Монстр повержен!");
                break;
            }
            monster.attack(hero);
            if(hero.health <= 0){
                System.out.println("Герой пал в бою...");
                break;
            }
        }

        // Warrior warrior = new Warrior("Центурион");
        // warrior.showInfo();
        // Mage mage = new Mage("Gandalf");
        // mage.showInfo();
        Mage mage = new Mage("Мерлин");
        Monster monster2 = new Monster("Зомби", 360, 48);
        mage.FireBall(monster2);
        mage.FireBall(monster2);
        mage.FireBall(monster2);


    }
}
