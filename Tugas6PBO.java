package com.mycompany.tugas6pbo;

import java.util.Random;

public class Tugas6PBO {
    public static void main(String[] args) {

        int[] data = new int[100000];
        Random rand = new Random();

        // Isi array dengan angka random
        for (int i = 0; i < data.length; i++) {
            data[i] = rand.nextInt(100000);
        }

        StopWatch sw = new StopWatch();

        sw.start(); // mulai hitung waktu

        // Selection Sort
        for (int i = 0; i < data.length - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < data.length; j++) {
                if (data[j] < data[minIndex]) {
                    minIndex = j;
                }
            }

            // tukar
            int temp = data[i];
            data[i] = data[minIndex];
            data[minIndex] = temp;
        }

        sw.stop(); // berhenti hitung waktu

        System.out.println("Waktu eksekusi: " + sw.getElapsedTime() + " milidetik");
    }
}