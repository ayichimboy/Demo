package org.example;

import java.util.Scanner;

public class StringDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Which Country Qualified for the world Cup? ");

        String worldcup = scanner.nextLine();

        System.out.println("Which Country Qualified for the World Cup? " + worldcup);
    }
}
