package q2;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import dataStructures.Deque;

public class bluepelican526 {
    public static void main(String[] args) {
        try {
            var file = new Scanner(new File("Langdat/Marquee.dat"));
            int shift = 0;
            String line = "0";
            var deq = new Deque<String>();

            while (file.hasNextLine()) {
                shift = file.nextInt();
                file.nextLine();
                line = file.nextLine();
                System.out.println(shift);
                System.out.println(line);
                System.out.println("shifted: ");
                for (int x = 0; x < line.split("").length; x++) {
                    deq.enqueueRear(line.split("")[x]);
                }

                for (int x = 0; x < shift; x++) {
                    deq.enqueueFront(deq.dequeueRear());
                }
                for (int x = 0; x < 40; x++) {
                    System.out.print(deq.dequeueRear());
                }
                System.out.println();
            }
            file.close();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
/*
7
DELL 29.85 VIGN 14.82 MOT 26.27 JDSU 1.95 PAGE .94 MCLL .32 
shifted: 
CM 49. EGAP 59.1 USDJ 72.62 TOM 28.41 NG
22
VSSL 22.80 CCC 18.22 IBM 12.66 COK 11.86 AL 22.00 
shifted: 
.21 MBI 22.81 CCC 08.22 LSSVIV 58.92 LLE
12
UUJ 11.01 HP 23.27 CSCO 19.86 ZW 12.75 BTDF 22.96
shifted: 
7.21 WZ 68.91 OCSC 72.32 PH 10.11 JUUD 2  
*/