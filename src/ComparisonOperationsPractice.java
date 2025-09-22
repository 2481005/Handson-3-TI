public class ComparisonOperationsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Perbandingan
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * operator perbandingan dan memahami perilakunya dengan tipe data berbeda.
         */

        // ===== PERBANDINGAN NUMERIK DASAR =====
        System.out.println("=== PERBANDINGAN NUMERIK DASAR ===");

        // Latihan 1: Berlatih semua operator perbandingan dengan integers
        // - Buat dua variabel integer: firstNum = 25, secondNum = 18
        int firstNum = 25;
        int secondNum = 18;

        // - Bandingkan firstNum > secondNum dan print hasilnya dengan pesan deskriptif
        System.out.println("firstNum > secondNum: " + (firstNum > secondNum)); // true

        // - Bandingkan firstNum < secondNum dan print hasilnya dengan pesan deskriptif
        System.out.println("firstNum < secondNum: " + (firstNum < secondNum)); // false

        // - Bandingkan firstNum >= secondNum dan print hasilnya dengan pesan deskriptif
        System.out.println("firstNum >= secondNum: " + (firstNum >= secondNum)); // true

        // - Bandingkan firstNum <= secondNum dan print hasilnya dengan pesan deskriptif
        System.out.println("firstNum <= secondNum: " + (firstNum <= secondNum)); // false

        // - Bandingkan firstNum == secondNum dan print hasilnya dengan pesan deskriptif
        System.out.println("firstNum == secondNum: " + (firstNum == secondNum)); // false

        // - Bandingkan firstNum != secondNum dan print hasilnya dengan pesan deskriptif
        System.out.println("firstNum != secondNum: " + (firstNum != secondNum)); // true

        // ===== PERBANDINGAN FLOATING-POINT =====
        System.out.println("\n=== PERBANDINGAN FLOATING-POINT ===");

        // Latihan 2: Bekerja dengan perbandingan angka floating-point
        // - Buat dua variabel double: price1 = 19.99, price2 = 20.0
        double price1 = 19.99;
        double price2 = 20.0;

        // - Bandingkan harga mana yang lebih murah menggunakan operator perbandingan yang sesuai
        System.out.println("price1 < price2: " + (price1 < price2)); // true

        // - Periksa apakah perbedaan antara harga kurang dari 1.0
        System.out.println("Difference < 1.0: " + (Math.abs(price1 - price2) < 1.0)); // true

        // - Buat skenario dimana dua nilai double seharusnya "sama" tetapi tidak karena presisi
        double a = 0.1 + 0.2;
        double b = 0.3;
        System.out.println("0.1 + 0.2 == 0.3: " + (a == b)); // false karena floating point

        // ===== PERBANDINGAN KARAKTER =====
        System.out.println("\n=== PERBANDINGAN KARAKTER ===");

        // Latihan 3: Bandingkan karakter menggunakan operator perbandingan
        // - Buat dua variabel char: letter1 = 'A', letter2 = 'B'
        char letter1 = 'A';
        char letter2 = 'B';

        // - Bandingkan letter1 < letter2 dan jelaskan mengapa hasilnya masuk akal (nilai ASCII)
        System.out.println("letter1 < letter2: " + (letter1 < letter2)); // true, karena 'A'(65) < 'B'(66)

        // - Bandingkan huruf kecil dengan huruf besar dan amati hasilnya
        char lower = 'a';
        System.out.println("'a' > 'A': " + (lower > letter1)); // true, karena 'a'(97) > 'A'(65)

        // - Periksa apakah suatu karakter adalah digit dengan membandingkannya dengan '0' dan '9'
        char digit = '5';
        boolean isDigit = (digit >= '0') && (digit <= '9');
        System.out.println("'5' is digit: " + isDigit); // true

        // ===== PERBANDINGAN STRING =====
        System.out.println("\n=== PERBANDINGAN STRING ===");

        // Latihan 4: Pahami jebakan perbandingan string dan metode yang benar
        // - Buat dua variabel String dengan konten yang sama: name1 = "Java", name2 = "Java"
        String name1 = "Java";
        String name2 = "Java";

        // - Bandingkan name1 == name2 dan print hasilnya
        System.out.println("name1 == name2: " + (name1 == name2)); // true, karena string literal sama

        // - Buat string lain: name3 = new String("Java")
        String name3 = new String("Java");

        // - Bandingkan name1 == name3 dan print hasilnya - jelaskan mengapa berbeda dari di atas
        System.out.println("name1 == name3: " + (name1 == name3)); // false, karena objek beda

        // - Gunakan metode .equals() untuk membandingkan name1 dan name3 dengan benar
        System.out.println("name1.equals(name3): " + name1.equals(name3)); // true, isi sama

        // - Demonstrasikan perbandingan case-sensitive dengan .equals()
        System.out.println("\"Java\".equals(\"java\"): " + "Java".equals("java")); // false

        // - Demonstrasikan perbandingan case-insensitive dengan .equalsIgnoreCase()
        System.out.println("\"Java\".equalsIgnoreCase(\"java\"): " + "Java".equalsIgnoreCase("java")); // true

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\n=== APLIKASI PRAKTIS ===");

        // Latihan 5: Gunakan perbandingan dalam skenario dunia nyata
        // - Buat variabel untuk pengecekan nilai siswa
        int grade = 85;
        int passingGrade = 60;
        int honorRoll = 90;

        // - Periksa apakah siswa lulus menggunakan operator perbandingan
        System.out.println("Lulus: " + (grade >= passingGrade)); // true

        // - Periksa apakah siswa memenuhi syarat untuk honor roll
        System.out.println("Honor Roll: " + (grade >= honorRoll)); // false

        // - Buat skenario verifikasi usia
        int age = 17;
        int drivingAge = 16;
        int votingAge = 18;
        int drinkingAge = 21;

        // - Periksa kelayakan untuk mengemudi, memilih, dan minum menggunakan perbandingan
        System.out.println("Boleh mengemudi: " + (age >= drivingAge)); // true
        System.out.println("Boleh memilih: " + (age >= votingAge)); // false
        System.out.println("Boleh minum: " + (age >= drinkingAge)); // false

        // Latihan 6: Skenario shopping dan discount
        // - Buat variabel untuk skenario belanja
        int originalPrice = 100;
        int discountThreshold = 50;
        int customerAge = 65;
        int seniorAge = 60;

        // - Periksa apakah pembelian memenuhi syarat untuk diskon bulk (harga > threshold)
        boolean bulkDiscount = originalPrice > discountThreshold;
        System.out.println("Diskon bulk: " + bulkDiscount); // true

        // - Periksa apakah pelanggan memenuhi syarat untuk diskon senior
        boolean seniorDiscount = customerAge >= seniorAge;
        System.out.println("Diskon senior: " + seniorDiscount); // true

        // - Gabungkan kondisi untuk menentukan kelayakan akhir
        boolean eligibleForDiscount = bulkDiscount || seniorDiscount;
        System.out.println("Kelayakan diskon akhir: " + eligibleForDiscount); // true

        // ===== PENGUJIAN BATAS =====
        System.out.println("\n=== PENGUJIAN BATAS ===");

        // Latihan 7: Test edge cases dan kondisi batas
        // - Buat variabel 'score' dengan nilai 100
        int score = 100;

        // - Periksa apakah score berada dalam rentang yang valid (0 sampai 100) menggunakan dua operasi perbandingan
        boolean validScore = (score >= 0) && (score <= 100);
        System.out.println("Score valid: " + validScore); // true

        // - Test nilai batas: apa yang terjadi dengan score = 0, score = 100, score = -1, score = 101
        int[] testScores = {0, 100, -1, 101};
        for (int s : testScores) {
            System.out.println("Score " + s + " valid? " + ((s >= 0) && (s <= 100)));
        }

        // - Buat pengecekan rentang suhu (rentang valid: -10 sampai 40 derajat Celsius)
        int temperature = 25;
        boolean tempValid = (temperature >= -10) && (temperature <= 40);
        System.out.println("Temperature valid: " + tempValid); // true

        // Latihan 8: Rantai perbandingan dan kondisi kompleks
        // - Buat variabel: height = 175, minHeight = 160, maxHeight = 200
        int height = 175;
        int minHeight = 160;
        int maxHeight = 200;

        // - Periksa apakah tinggi berada dalam rentang yang dapat diterima menggunakan operator perbandingan
        boolean heightValid = (height >= minHeight) && (height <= maxHeight);
        System.out.println("Tinggi valid: " + heightValid); // true

        // - Buat sistem penilaian menggunakan beberapa perbandingan:
        // score >= 90: "A", score >= 80: "B", score >= 70: "C", score >= 60: "D", selainnya: "F"
        score = 85; // contoh nilai
        char gradeLetter;
        if (score >= 90) gradeLetter = 'A';
        else if (score >= 80) gradeLetter = 'B';
        else if (score >= 70) gradeLetter = 'C';
        else if (score >= 60) gradeLetter = 'D';
        else gradeLetter = 'F';

        System.out.println("Grade huruf: " + gradeLetter); // B
    }
}

