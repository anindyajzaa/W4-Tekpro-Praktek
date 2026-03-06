// ******************************************************
// Strings.java
//
// Mengurutkan array String menggunakan Sorting class.
// ******************************************************

import java.util.Scanner;

public class Strings
{
    public static void main(String[] args)
    {
        String[] wordList;
        int size;
        Scanner scan = new Scanner(System.in);

        System.out.print("\nBerapa banyak kata yang ingin diurutkan? ");
        size = scan.nextInt();
        scan.nextLine(); // membersihkan newline

        wordList = new String[size];

        System.out.println("\nMasukkan kata-katanya...");
        for (int i = 0; i < size; i++)
            wordList[i] = scan.nextLine();

        // Memanggil selection sort
        Sorting.insertionSort(wordList);

        System.out.println("\nKata setelah diurutkan (ascending)...");
        for (int i = 0; i < size; i++)
            System.out.print(wordList[i] + " ");

        System.out.println();
        scan.close();
    }
}