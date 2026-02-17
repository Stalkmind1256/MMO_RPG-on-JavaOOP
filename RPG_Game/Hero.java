package RPG_Game;

public class Hero {
    String name;
    double health;
    double power;


    public Hero(String hero_name, double hero_health, double hero_power){
    name = hero_name;
    health = hero_health;
    power = hero_power;
}

void showInfo(){
    System.out.println("Имя героя: " + name);
    System.out.println("❤️ Здоровье: " + health);
    System.out.println("⚔️ Сила атаки: " + power);
}

void takeDamage(double damage){
    health = health - damage;
    // System.out.println("Получен урон: " + damage);
    if (health <= 0) {
        health = 0;
        // System.out.println("Герой умер");
    }
}

void attack(Monster target){
    target.takeDamage(power);
    System.out.println(this.name + " атакует " + target.name + " и наносит " + power + " урона! " +
        "у " + target.name + " осталось " + target.health + " HP"
    );
}


}


