package com.yota.Characters;
import com.yota.Character;
public class Rogue extends Character{
    public Rogue(){super("Rogue", "Assassin", 18, 35, false);}
    @Override
    public int passiveEffect(Character enemy, Character Player){
        //25% шанс увернуться и контратаковать (50% урона)





        return 5;
    }
}
