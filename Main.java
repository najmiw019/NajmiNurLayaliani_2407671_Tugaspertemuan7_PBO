package com.mycompany.tugas7_enkapsulasi;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int[] angka = new int[100000];
        Random rand = new Random();
        for (int i = 0; i < angka.length; i++) {
            angka[i] = rand.nextInt(100000);
        }

        // Membuat objek StopWatch
        StopWatch sw = new StopWatch();

        System.out.println("Memulai Selection Sort untuk 100.000 angka...");
        
        // Mulai stopwatch
        sw.start();

        // Algoritma Selection Sort
        selectionSort(angka);

        // Berhentikan stopwatch
        sw.stop();

        System.out.println("Proses pengurutan selesai.");
        System.out.println("Waktu yang dibutuhkan: " + sw.getElapsedTime() + " milidetik.");
    }

    // Fungsi Selection Sort
    public static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int indexMin = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[indexMin]) {
                    indexMin = j;
                }
            }
            // Tukar posisi
            int temp = arr[indexMin];
            arr[indexMin] = arr[i];
            arr[i] = temp;
        }
    }
}
