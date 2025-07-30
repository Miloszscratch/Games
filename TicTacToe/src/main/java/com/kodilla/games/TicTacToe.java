package com.kodilla.games;

import java.util.Random;
import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {
        Board board = new Board();
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        Game game = new Game(board, scanner, random);
        game.play();
        scanner.close();
    }
}