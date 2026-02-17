package RPG_Game;

public class Monster {
    String name;
    double health;
    double power;

    public Monster(String monster_name, double monster_health, double monster_power){
        name = monster_name;
        health = monster_health;
        power = monster_power;
    }

    void showInfo(){
    System.out.println("Имя монстра: " + name);
    System.out.println("❤️ Здоровье: " + health);
    System.out.println("⚔️ Сила атаки: " + power);
    }

    void takeDamage(double damage){
    health = health - damage;
    // System.out.println("Получен урон: " + damage);
    if (health <= 0) {
        health = 0;
        // System.out.println("Монстр умер");
    }
}

    void attack(Hero target){   
        target.takeDamage(power);
        System.out.println(this.name + " атакует " + target.name + " и наносит " + power + " урона! " +
        "у " + target.name + " осталось " + target.health + " HP"
    );
    }
    
    
}




