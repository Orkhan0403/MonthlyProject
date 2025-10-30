package com.example.monthlyproject;

import java.util.Random;

public class ComputerPlayer extends Player{
    private Random random;

    public ComputerPlayer(String name, int score, Random random) {
        super(name, score);
        this.random = random;
    }

    @Override
    public String makeChoice(String[] availableMoves) {
        int index = random.nextInt(availableMoves.length);
        return availableMoves[index];
    }
}
