package com.yota.Characters;
import com.yota.Character;
public class Paladin extends Character{
    public Paladin(){super("Paladin", "Tank/Healer", 12, 55, false);}
    //Раз в бой лечит себя на 15 HP    
    @Override
    public int passiveEffect(Character enemy, Character Player){
        int dmg = this.damage;
        return dmg;
    }

    public boolean specialTurn(Character enemy){
        int heal = 15;
        for (int i = 0; i < 1; i++){
            enemy.getHeal(heal);
        }
    }
}
