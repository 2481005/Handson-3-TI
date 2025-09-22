public class MathOperationsPractice {
        public static void main(String[] args) {
            /*
             * PRAKTIK HANDS-ON: Operasi Matematika
             *
             * Instruksi: Lengkapi semua latihan di bawah ini untuk berlatih
             * operator aritmatika dan memahami berbagai operasi numerik.
             */

            // ===== OPERATOR ARITMATIKA DASAR =====
            System.out.println("=== OPERATOR ARITMATIKA DASAR ===");

            // Latihan 1: Berlatih operasi aritmatika dasar
            // - Deklarasikan dua integer: num1 = 25, num2 = 4
            {
                int num1 = 25;
                int num2 = 4;
                // - Hitung dan simpan hasil penjumlahan num1 dan num2
                int hasil1 = num1 + num2;
                // - Hitung dan simpan hasil pengurangan num1 dan num2
                int hasil2 = num1 - num2;
                // - Hitung dan simpan hasil perkalian num1 dan num2
                int hasil3 = num1 * num2;
                // - Hitung dan simpan hasil pembagian num1 dibagi num2 (pembagian integer)
                int hasil4 = num1 / num2;
                // - Hitung dan simpan sisa bagi num1 dibagi num2 (modulus)
                int hasil5 = num1 % num2;
                // - Print semua hasil dengan label yang deskriptif
                System.out.println("1. Hasil Penjumlahan: " + hasil1);
                System.out.println("2. Hasil Pengurangan: " + hasil2);
                System.out.println("3. Hasil Perkalian: " + hasil3);
                System.out.println("4. Hasil Pembagian: " + hasil4);
                System.out.println("5. Hasil Modulo: " + hasil5);
            }
                // ===== PEMBAGIAN INTEGER VS FLOATING-POINT =====
                System.out.println("\\n=== PEMBAGIAN INTEGER VS FLOATING-POINT ===");
            // Latihan 2: Jelajahi berbagai jenis pembagian
            // - Lakukan pembagian integer: 17 / 5 dan simpan hasilnya
            {
                int n1 = 17;
                int n2 = 5;
                int hasil = n1 / n2;
                // - Lakukan pembagian floating-point: 17.0 / 5 dan simpan hasilnya
                float n3 = 17.0f;
                double hasilfloat = n3 / n2;
                // - Konversi integer ke double sebelum pembagian: (double)17 / 5 dan simpan hasilnya
                double hasildouble = 17.0 / n2;
                // - Print ketiga hasil pembagian dan amati perbedaannya
                System.out.println("6. Hasil Pembagian Integer: " + hasil);
                System.out.println("7. Hasil Pembagian floating-point: " + hasilfloat);
                System.out.println("8. Hasil Konversi integer ke double: " + hasildouble);
            }
            // ===== KALKULASI PRAKTIS =====
            System.out.println("\\n=== KALKULASI PRAKTIS ===");

            // Latihan 3: Selesaikan masalah dunia nyata menggunakan operator aritmatika
            // - Hitung luas persegi panjang dengan panjang 12.5 dan lebar 8.3
            {
                double p = 12.5;
                double l = 8.3;
                double hasilLuas = p * l;
                // - Hitung keliling persegi panjang yang sama
                double hasilKeliling = 4 * hasilLuas;
                // - Hitung total harga: 3 barang dengan harga $15.99 masing-masing, dengan pajak 8%
                double totalHargaBarang = 3 * 15.99;
                double pajak =  0.08;
                double setelahPajak = totalHargaBarang * 0.08;
                // - Konversi suhu dari Celsius ke Fahrenheit menggunakan rumus: F = (C * 9/5) + 32
                // Gunakan Celsius = 25
                double celsius = 25;
                double keFahrenheit = (celsius * 9 / 5) + 32;
                // - Hitung berapa minggu penuh dalam 50 hari dan berapa hari sisanya
                int hari = 50;
                int minggu = hari / 7;
                double sisaHari =  hari % 7;
                // - Print semua kalkulasi dengan label dan format yang sesuai
                System.out.println("1. Hasil Luas Persegi Panjang: " + hasilLuas);
                System.out.println("2. Hasil Keliling Persegi Panjang: " + hasilKeliling);
                System.out.println("3. Hasil Dollar setelah Pajak: " + setelahPajak);
                System.out.println("4. Hasil Konversi Suhu: " + keFahrenheit);
                System.out.println("5. Hasil sisa Hari: " + sisaHari);
            }
            // ===== KALKULASI KOMPLEKS =====
            System.out.println("\\n=== KALKULASI KOMPLEKS ===");

            // Latihan 4: Berlatih ekspresi matematika yang kompleks
            // - Hitung jarak menggunakan rumus: jarak = kecepatan * waktu
            // Gunakan kecepatan = 65.5 km/jam dan waktu = 2.75 jam
                double kecepatan = 65.5; // km/jam
                double waktu = 2.75; //jam
                double jarak = kecepatan * waktu;
                System.out.println(" Menghitung Jarak");
                System.out.println("jarak tempuh adalah: " + jarak + "km" );
            // - Hitung bunga majemuk menggunakan rumus sederhana: jumlah = pokok * (1 + suku_bunga) ^ waktu
            // Gunakan Math.pow() untuk perpangkatan
                double pokok = 1000.0;
                double suku_bunga = 0.05;
                int waktuTahun = 3;
                double jumlah = pokok * Math.pow((1 + suku_bunga), waktuTahun);
                System.out.println("Menghitung Bunga Majemuk");
                System.out.println("Jumlah total setelah" + waktuTahun + " tahun adalah: Rp" + jumlah);
            // pokok = 1000, suku_bunga = 0.05 (5%), waktu = 3 tahun

            // - Hitung rata-rata dari lima nilai ujian: 85, 92, 78, 96, 88
                double nilaiA = 85.0;
                double nilaiB = 92.0;
                double nilaiC = 78.0;
                double nilaiD = 96.0;
                double nilaiE = 88.0;

                double nilaiTotal = nilaiA + nilaiB + nilaiC + nilaiD + nilaiE;
                double rataRata = nilaiTotal / 5;
                System.out.println("Menghitung Rata - rata");
                System.out.println("Rata - rata nilai ujian adalah: " + rataRata);
            // - Print semua hasil dengan format yang proper (pertimbangkan menggunakan String.format())

        }
    }
