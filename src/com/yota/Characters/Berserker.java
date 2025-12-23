package com.yota.Characters;
import com.yota.Character;
public class Berserker extends Character{
    public Berserker(){super("Berserker", "Assassin", 20, 40, false);}
    @Override
    public int passiveEffect(Character enemy, Character Player){
        int dmg = this.damage;
        if(enemy.getHP()<(int)(enemy.getMaxHp()*0.3)){
            dmg += (int)(dmg*0.5);
            isActive = true;
        }
        return dmg;
    }
    @Override
    public boolean passiveIsActive(){
        return isActive;
    }
}
