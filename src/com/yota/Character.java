package com.yota;

public class Character {

    private String name;
    private String role;
    public  int damage; 
    public int hp; 
    public int maxHp;
    public boolean isActive = false; 
    public boolean isSpecialTurn = false; 

    public Character(String name, String role, int damage, int hp, boolean isActive){
        this.name = name;
        this.role = role;
        this.damage = damage;
        this.hp = hp;
        this.maxHp = hp;
        this.isActive = isActive;
    }

    public int passiveEffect(Character Enemy, Character Player){
        return damage;
    }

    public boolean specialTurn(Character Enemy){return false;}

    public int getHeal(heal){
        return this.maxHp = this.hp + heal;
    }

    public String getName() { return name; }
    public int getDamage() { return damage; }
    public int getHP() { return hp; }
    public int getMaxHp() { return maxHp; }
    public boolean passiveIsActive(){ return isActive; }
    public boolean isSpecialTurn(){ return isSpecialTurn; }

    // public String getCharacterList() {
    //     String characters = this.name + 
    //                         ". Role: " + this.role + 
    //                         ". Damage: " + this.damage + 
    //                         ". HP: " + this.hp;
    //     System.out.println(characters);
    //     return characters;
    // }

    public boolean isDead(){
        return hp<=0; // hp>0 -> false     hp<0 -> true
    }

    public void attack(Character Enemy, Character Player){
        int finalDamage = passiveEffect(Enemy, Player);
        Enemy.hp -= finalDamage;
        this.damage = finalDamage;
    }
}
