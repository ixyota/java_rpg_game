package com.yota;

import com.yota.Characters.Archer;

public class Main {
    
    public static void main(String[] args) {
        Game game = new Game();
        
        Character player = game.chooseCharacter();
        Character enemy = new Archer();
        
        game.startGame(player, enemy);
        
    }
}