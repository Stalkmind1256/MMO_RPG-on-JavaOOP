package RPG_Game;

public class Mage extends Hero{

    double mana = 100;

    public Mage(String name){
        super(name, 80, 30);

    }

    void FireBall(Monster target){
        if(mana >= 30){
            target.takeDamage(power * 3);
            mana = mana - 30;
            System.out.println(this.name + " атакует " + target.name + 
                   " и наносит " + (power * 3) + " урона! " +
                   "у " + target.name + " осталось " + target.health + " HP. " +
                   "Мана: " + mana + "/100");
        }else{
            System.out.println("Не хватает маны");
        }
        
        
    }

}
