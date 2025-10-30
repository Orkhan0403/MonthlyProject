package com.example.monthlyproject;

import java.util.Scanner;

public class HumanPlayer extends Player {
    private Scanner scanner;
    int secim;

    public HumanPlayer(String name, int score, Scanner scanner) {
        super(name, score);
        this.scanner = scanner;
    }

    @Override
    public String makeChoice(String[] availableMoves) {
        System.out.println("Seçim edin: ");
        for (int i = 0; i < availableMoves.length; i++) {
            System.out.println((i+1)+"."+availableMoves[i]);

        }

        do{
            System.out.println("1-3 arası rəqəm daxil edin:");
            secim= scanner.nextInt();

        }while(secim<1 || secim>3);
        return availableMoves[secim-1];

    }
}
