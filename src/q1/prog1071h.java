package q1;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import dataStructures.*;

public class prog1071h {
    public static void main(String[] args) {
        try {

            var command = new Scanner(new File("Langdat/buysell.txt"));
            var input = new Scanner(new File("Langdat/bginvtry.txt"));
            queueStack<String> wha = new queueStack<>();
            double[][] inventory = new double[10][3];
            double totalmoney = 0;
            System.out.println("Sarting Stock: ");
            for (int x = 0; x < 10; x++) {
                for (int y = 0; y < 3; y++) {
                    if (input.hasNext()) {
                        inventory[x][y] = input.nextDouble();
                        System.out.print(inventory[x][y] + " ");
                    }

                }
                System.out.println();
            }

            while (command.hasNext()) {
                wha.push(command.nextLine());
            }
            String line = "0";
            String[] split = new String[4];
            while (wha.size() > 0) {
                line = wha.pop();
                if (line.split(" ").length == 3) {
                    for (int x = 0; x < 3; x++) {
                        split[x] = line.split(" ")[x];
                    }
                } else {
                    for (int x = 0; x < 4; x++) {
                        split[x] = line.split(" ")[x];
                    }
                }

                if (split[0].equals("B")) {
                    inventory[Integer.parseInt(split[1]) - 1][1] += Double.parseDouble(split[2]);
                    totalmoney -= Double.parseDouble(split[3]);
                } else {
                    inventory[Integer.parseInt(split[1]) - 1][1] -= Double.parseDouble(split[2]);
                    totalmoney += inventory[Integer.parseInt(split[1]) - 1][1]
                            * inventory[Integer.parseInt(split[1]) - 1][2];
                }
            }
            System.out.println("New stock: "); 
            for (int x = 0; x < 10; x++) {
                for (int y = 0; y < 3; y++) {
                    System.out.print(inventory[x][y] + " ");
                }
                System.out.println();
            }

            command.close();
            input.close();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

}
/*
Sarting Stock: 
1.0 50.0 1298.0 
2.0 50.0 107.5 
3.0 100.0 248.85 
4.0 5000.0 1.07 
5.0 20.0 489.75 
6.0 5.0 586.24 
7.0 30.0 84.23 
8.0 600.0 24.73 
9.0 1500.0 19.99 
10.0 15.0 238.99 
New stock: 
1.0 13.0 1298.0 
2.0 2.0 107.5 
3.0 87.0 248.85 
4.0 5750.0 1.07 
5.0 22.0 489.75 
6.0 4.0 586.24 
7.0 40.0 84.23 
8.0 600.0 24.73 
9.0 1010.0 19.99 
10.0 24.0 238.99  */