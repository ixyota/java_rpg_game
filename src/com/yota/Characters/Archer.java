package com.yota.Characters;
import com.yota.Character;
public class Archer extends Character{
    public Archer() {super("Archer", "Marksman", 15, 46, false);}
    @Override
    public int passiveEffect(Character enemy, Character Player){
        int dmg = this.damage;
        if(enemy.getHP()<=enemy.getMaxHp()/2){
            dmg += (int)(dmg*0.4);
            isActive = true;
        }
        return dmg;
    }
    @Override
    public boolean passiveIsActive(){
        return isActive;
    }
}
