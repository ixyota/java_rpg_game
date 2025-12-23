package com.yota.Characters;
import com.yota.Character;
import java.util.Random;
public class Hunter extends Character{
    public Hunter(){super("Hunter", "Marksman", 14, 38, false);}
    @Override
    public int passiveEffect(Character enemy, Character player){
        //30% шанс двойного выстрела (доп. урон = 50% базового)
        int dmg = this.damage;
        return dmg;}

    @Override
    public boolean specialTurn(Character enemy){
        int dmg = this.damage / 2;
        Random rand = new Random();
        int rand_percent =rand.nextInt(101);
        if(rand_percent>70){
            isSpecialTurn = true;
            // damage = this.dmg;
            // attack(enemy, enemy);            
        }
        return true;
    }
    @Override
    public boolean passiveIsActive(){
        return isActive;
    }
    @Override
    public void attack(Character Enemy, Character Player){
        int finalDamage = passiveEffect(Enemy, Player);
        Enemy.hp -= finalDamage;
        this.damage = finalDamage;
        
    }
}
