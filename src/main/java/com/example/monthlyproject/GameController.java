package com.example.monthlyproject;

import java.util.Random;
import java.util.Scanner;

public class GameController {
    private static final String[] MOVES = {"Daş", "Qayçı", "Kağız"};
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        HumanPlayer human=new HumanPlayer("Orxan",0,scanner);
        ComputerPlayer computer=new ComputerPlayer("Komputer",0,random);
        System.out.println("-------Taş,Kağit,Makas Oyununa Xoş Gəlmisiniz!-------");
        String continueGame;
        continueGame = "y";
        while(continueGame.equalsIgnoreCase("y")&& human.getScore() < 3 && computer.getScore() < 3){
            String humanChoice = human.makeChoice(MOVES);
            String computerChoice = computer.makeChoice(MOVES);
            System.out.println(human.getName()+" secdi: "+humanChoice);
            System.out.println(computer.getName()+" secdi: "+computerChoice);
            if(humanChoice.equals(computerChoice)){
                System.out.println("Bərabərlik!");
            }else if ((humanChoice.equals("Daş") && computerChoice.equals("Qayçı"))||(humanChoice.equals("Qayçı")&& computerChoice.equals("Kağız")) ||(humanChoice.equals("Kağız")&&computerChoice.equals("Daş"))){
                System.out.println(human.getName()+" Qazandi!!!");
                human.increaseScore();

            }else{
                System.out.println(computer.getName()+" Qazandi!!!");
                computer.increaseScore();
            }
            System.out.println("Cari Hesab:");
            System.out.println(human.getName()+"="+human.getScore());
            System.out.println(computer.getName()+"="+computer.getScore());
            System.out.println("Davam etmək istəyirsiniz? (y/n): ");
            continueGame= scanner.next();
        }
        System.out.println("Yekun hesab: "+human.getScore()+" - "+computer.getScore());
        if (human.getScore() == 3) {
            System.out.println(human.getName() + " ümumi qalib oldu!!!");
        } else if (computer.getScore() == 3) {
            System.out.println(computer.getName() + " ümumi qalib oldu!!!");
        } else {
            System.out.println("Oyun dayandırıldı.");
        }
        scanner.close();

    }
}
