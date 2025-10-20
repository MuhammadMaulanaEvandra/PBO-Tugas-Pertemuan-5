package com.Tugas5;

import java.util.Scanner;

public class Mahasiswa {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("NPM             : ");
        String npm = input.nextLine();

        System.out.print("Nama            : ");
        String nama = input.nextLine();

        System.out.print("Nilai Kehadiran : ");
        double absen = input.nextDouble();

        System.out.print("Nilai Tugas     : ");
        double tugas = input.nextDouble();

        System.out.print("Nilai UTS       : ");
        double uts = input.nextDouble();

        System.out.print("Nilai UAS       : ");
        double uas = input.nextDouble();

        // kalau sesuai dengan soal, "(0.3 * tugas)" tapi sepertinya soalnya typo
        
        // double nilaiAkhir = (0.1 * absen) + (0.2 * tugas) + (0.3 * tugas) + (0.4 * uas);

        double nilaiAkhir = (0.1 * absen) + (0.2 * tugas) + (0.3 * uts) + (0.4 * uas);

        char grade;
        String keterangan;


        if(nilaiAkhir <= 45){
            grade = 'E';
            keterangan = "KURANG SEKALI";
        } else if (nilaiAkhir <= 56){
            grade = 'D';
            keterangan = "KURANG";
        } else if (nilaiAkhir <= 66){
            grade = 'C';
            keterangan = "CUKUP"; 
        } else if (nilaiAkhir <= 76){
            grade = 'B';
            keterangan = "BAIK";
        } else {
            grade = 'A';
            keterangan = "ISTIMEWA";
        }

        System.out.println("\n=== Hasil Akhir ====");
        System.out.println("NPM Mahasiswa  : " + npm);
        System.out.println("Nama Mahasiswa : " + nama);
        System.out.println("Nilai Akhir    : " + nilaiAkhir);
        System.out.println("Grade          : " + grade);
        System.out.println("Keterangan     : " + keterangan);
    }
}
