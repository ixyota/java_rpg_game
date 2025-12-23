package com.yota;
import com.yota.Characters.Archer;
import com.yota.Characters.Berserker;
import com.yota.Characters.Healer;
import com.yota.Characters.Hunter;
import com.yota.Characters.Mage;
import com.yota.Characters.Paladin;
import com.yota.Characters.Rogue;
import com.yota.Characters.Warrior;
import java.util.Random;
import java.util.Scanner;


public class Game {
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    public static final String WHITE = "\u001B[37m";
    final Scanner scan = new Scanner(System.in);
     
        public Character chooseCharacter() {
            System.out.println(Game.PURPLE + "Выберите класс персонажа(Введите номер персонажа):");
            System.out.printf("%-3s %-12s %-14s %-5s %-5s %-50s%n", " ", "Персонаж", "Роль", "Урон", "HP", "Уникальная способность");
            System.out.printf("%-3s %-12s %-14s %-5s %-5s %-50s%n", "1", "Warrior", "Fighter", "15", "50", "Простой, сбалансированный боец, высокий HP");
            System.out.printf("%-3s %-12s %-14s %-5s %-5s %-50s%n", "2", "Archer", "Marksman", "12", "40", "Критический удар 40% урона, если HP врага <50%");
            System.out.printf("%-3s %-12s %-14s %-5s %-5s %-50s%n", "3", "Mage", "Mage", "20", "35", "+10 урона при атаке издалека (или по слабому врагу)");
            System.out.printf("%-3s %-12s %-14s %-5s %-5s %-50s%n", "4", "Rogue", "Assassin", "18", "35", "25% шанс увернуться и контратаковать (50% урона)");
            System.out.printf("%-3s %-12s %-14s %-5s %-5s %-50s%n", "5", "Paladin", "Tank/Healer", "12", "55", "Раз в бой лечит себя на 15 HP");
            System.out.printf("%-3s %-12s %-14s %-5s %-5s %-50s%n", "6", "Berserker", "Damage", "20", "40", "Урон увеличивается на 50%, если HP <30%");
            System.out.printf("%-3s %-12s %-14s %-5s %-5s %-50s%n", "7", "Healer", "Support", "8", "45", "Лечит союзника на 20 HP раз в 2 хода");
            System.out.printf("%-3s %-12s %-14s %-5s %-5s %-50s%n", "8", "Hunter", "Marksman", "14", "38", "30% шанс двойного выстрела (доп. урон = 50% базового)" + Game.RESET);
            int choice = scan.nextInt();
        
        switch (choice) { 
            case 1: return new Warrior(); 
            case 2: return new Archer();
            case 3: return new Mage();
            case 4: return new Rogue();
            case 5: return new Paladin();
            case 6: return new Berserker();
            case 7: return new Healer();
            case 8: return new Hunter();
            default: return new Warrior();
        }}
    
    public Character chooseRandomCharacter () {
        Random rnd = new Random();                    
        int rand_choise = rnd.nextInt(3);  
        
        switch (rand_choise) { 
            case 1: return new Warrior(); 
            case 2: return new Archer();
            default: return new Mage();
        }
    }  

    public void startGame( Character Player, Character Enemy ){
        System.out.println(Game.YELLOW + " Fight! ");
        System.out.println(Player.getName() + " VS " + Enemy.getName() + Game.RESET);        
        // Цикл будет пока оба живы
        while(!Player.isDead() && !Enemy.isDead()){
            System.out.println(Game.WHITE + "--------  Новый раунд!  --------" + Game.RESET);//начало
            if(Player.passiveIsActive() == true){
                super.specialTurn();
                System.out.println(" Уникальный пассив активирован");
            }

            Player.attack(Enemy, Player); //мы атаковали 
            System.out.println(Game.GREEN + "Вы нанесли врагу " + Player.getDamage() + " урона!" + Game.RESET); //damage
            if(Enemy.isDead()){
                System.out.println(Enemy.getName() + " погиб!");
                break;
            }
            Enemy.attack(Player, Enemy); // враг атакует
            if(Enemy.isActive == true){System.out.println(Game.YELLOW + "Уникальный пассив активирован" + Game.RESET);}
            System.out.println(Game.RED + "Враг нанес " + Enemy.getDamage() + " урона!" + Game.RESET);
            System.out.println(Game.GREEN + "Ваш HP: " + Player.getHP() + "." + Game.RESET); // наш хп
            System.out.println(Game.RED + "HP врага: " + Enemy.getHP() + "." + Game.RESET); // хп врага
                    
        }
        // Итоги
        if(Player.isDead()){System.out.println(Game.YELLOW + "Вы проиграли!" + Game.RESET);} else{System.out.println(Game.YELLOW + "Вы победили!" + Game.RESET);}
    }
    
}
