package RPG_Game;

public class Archer extends Hero{
    double agility = 100;
    

    public Archer(String name){
        super(name, 100, 40);
    }

    void DoubleShot(Monster target){
        if(agility >= 30){
            target.takeDamage(power * 2);
            agility = agility - 40;
        }else if(agility > 0){
            target.takeDamage(power);
        }
        else{
            System.out.println("Не хватает ловкости для двойного выстрела");
        }
        

    }

}