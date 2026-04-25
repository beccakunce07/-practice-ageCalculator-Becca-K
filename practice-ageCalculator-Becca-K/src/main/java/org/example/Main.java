package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter the price of the item
        System.out.print("Hey how many years young are you? ");
        int age = scanner.nextInt();

        int numberCap = 100;
        int yearsLeftTil100 = numberCap - age;

        System.out.println("You have " + yearsLeftTil100 + " years til you turn " + numberCap + "!");
    }
}