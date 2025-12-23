package com.yota.Characters;
import com.yota.Character;
public class Mage extends Character{
    public Mage() {super("Mage", "Mage", 20, 35, false);}

    @Override
    public int passiveEffect(Character enemy, Character player){
        int dmg = this.damage;
        if(enemy.getDamage()<this.damage){
            dmg += 10;
            isActive = true;
        }
        return dmg;
    }

    @Override
    public boolean passiveIsActive(){
        return isActive;
    }
}
