package com.pluralsight;

import services.ReceiptService;
import ui.HomeScreen;

import java.util.Scanner;

/**
 * This is where the program starts.
 * It creates one Scanner and passes it to the home screen.
 */
public class TacoApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ReceiptService receiptService = new ReceiptService();
        HomeScreen homeScreen = new HomeScreen(scanner, receiptService);

        homeScreen.show();

        scanner.close();
    }
}
