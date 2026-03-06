// ******************************************************
// Numbers.java
//
// Mendemonstrasikan selectionSort pada array Integer.
// ******************************************************

import java.util.Scanner;

public class Numbers
{
    // --------------------------------------------
    // Membaca sejumlah bilangan bulat,
    // mengurutkannya, lalu menampilkannya.
    // --------------------------------------------
    public static void main (String[] args)
    {
        Integer[] intList;   // Pakai Integer (object), bukan int
        int size;
        Scanner scan = new Scanner(System.in);

        System.out.print("\nBerapa banyak angka yang ingin diurutkan? ");
        size = scan.nextInt();

        intList = new Integer[size];

        System.out.println("\nMasukkan angka-angkanya...");
        for (int i = 0; i < size; i++)
            intList[i] = scan.nextInt();  // autoboxing otomatis int → Integer

        // Memanggil selection sort
        Sorting.insertionSort(intList);

        System.out.println("\nAngka setelah diurutkan (ascending)...");
        for (int i = 0; i < size; i++)
            System.out.print(intList[i] + " ");

        System.out.println();
        scan.close();
    }
}