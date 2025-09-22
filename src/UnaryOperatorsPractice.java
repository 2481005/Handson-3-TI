public class UnaryOperatorsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Unary Operators
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk memahami
         * unary operators, terutama perbedaan antara pre dan post increment/decrement.
         */

        // ===== OPERATOR INCREMENT DAN DECREMENT =====
        System.out.println("=== OPERATOR INCREMENT DAN DECREMENT ===");

        // Latihan 1: Increment dan decrement dasar
        // - Buat variabel 'counter' dengan nilai 5
        int counter = 5;

        // - Gunakan pre-increment (++counter) dan print hasilnya
        System.out.println("Pre-increment: " + ++counter); // counter jadi 6, lalu dicetak

        // - Gunakan post-increment (counter++) dan print hasilnya
        System.out.println("Post-increment: " + counter++); // counter dicetak (6), lalu jadi 7
        System.out.println("Setelah post-increment: " + counter); // Bukti counter sekarang 7

        // - Reset counter ke 5, lalu gunakan pre-decrement (--counter) dan print hasilnya
        counter = 5;
        System.out.println("Pre-decrement: " + --counter); // counter jadi 4, lalu dicetak

        // - Gunakan post-decrement (counter--) dan print hasilnya
        System.out.println("Post-decrement: " + counter--); // counter dicetak (4), lalu jadi 3
        System.out.println("Setelah post-decrement: " + counter); // Bukti counter sekarang 3

        // ===== PERILAKU PRE vs POST INCREMENT =====
        System.out.println("\n=== PERILAKU PRE vs POST INCREMENT ===");

        // Latihan 2: Pahami perbedaan antara pre dan post increment
        // - Buat dua variabel: a = 10, b = 10
        int a = 10;
        int b = 10;

        // - Buat variabel 'result1' dan assign nilai dari ++a (pre-increment)
        int result1 = ++a;
        // - Print kedua 'a' dan 'result1' - amati nilainya
        System.out.println("Pre-increment: a = " + a + ", result1 = " + result1);

        // - Buat variabel 'result2' dan assign nilai dari b++ (post-increment)
        int result2 = b++;
        // - Print kedua 'b' dan 'result2' - amati nilainya
        System.out.println("Post-increment: b = " + b + ", result2 = " + result2);

        // - Jelaskan dalam komentar apa yang Anda amati tentang perbedaannya
        /*
         * Perbedaan:
         * ++a (pre-increment): Nilai 'a' diubah (ditambah 1) DULU, baru kemudian nilainya
         * digunakan untuk di-assign ke variabel lain atau dioperasikan.
         * b++ (post-increment): Nilai 'b' digunakan DULU untuk di-assign, baru kemudian
         * nilainya diubah (ditambah 1).
         */

        // ===== PERILAKU PRE vs POST DECREMENT =====
        System.out.println("\n=== PERILAKU PRE vs POST DECREMENT ===");

        // Latihan 3: Pahami perbedaan antara pre dan post decrement
        // - Buat dua variabel: x = 8, y = 8
        int x = 8;
        int y = 8;

        // - Print nilai dari --x (pre-decrement) dan kemudian print x lagi
        System.out.println("Pre-decrement: " + --x); // x jadi 7, lalu dicetak
        System.out.println("Nilai x setelah print: " + x);

        // - Print nilai dari y-- (post-decrement) dan kemudian print y lagi
        System.out.println("Post-decrement: " + y--); // y dicetak (8), lalu jadi 7
        System.out.println("Nilai y setelah print: " + y);

        // - Tulis komentar yang menjelaskan kapan decrement terjadi pada setiap kasus
        /*
         * Pada --x, decrement terjadi sebelum nilai digunakan/dicetak.
         * Pada y--, decrement terjadi setelah nilai digunakan/dicetak.
         */

        // ===== UNARY PLUS DAN MINUS =====
        System.out.println("\n=== UNARY PLUS DAN MINUS ===");

        // Latihan 4: Berlatih operator unary plus dan minus
        // - Buat variabel integer positif 'positive' dengan nilai 42
        int positive = 42;

        // - Buat variabel integer negatif 'negative' menggunakan operator unary minus pada positive
        int negative = -positive;

        // - Buat variabel 'backToPositive' menggunakan unary minus pada negative (membuatnya positif lagi)
        int backToPositive = -negative;

        // - Print ketiga variabel tersebut
        System.out.println("Positive: " + positive);
        System.out.println("Negative: " + negative);
        System.out.println("Back to Positive: " + backToPositive);

        // - Demonstrasikan bahwa unary plus tidak mengubah nilai (buat variabel dengan +positive)
        int stillPositive = +positive;
        System.out.println("Nilai dengan unary plus: " + stillPositive);

        // ===== OPERATOR BOOLEAN NOT =====
        System.out.println("\n=== OPERATOR BOOLEAN NOT ===");

        // Latihan 5: Berlatih operator boolean NOT
        // - Buat variabel boolean 'isReady' dengan nilai true
        boolean isReady = true;

        // - Buat boolean lain 'isNotReady' menggunakan operator NOT (!) pada isReady
        boolean isNotReady = !isReady;

        // - Print kedua variabel
        System.out.println("isReady: " + isReady);
        System.out.println("isNotReady: " + isNotReady);

        // - Buat ekspresi boolean yang mengecek apakah suatu angka TIDAK sama dengan nol
        // Gunakan angka apapun dan print hasilnya
        int number = 10;
        System.out.println("Apakah number TIDAK sama dengan nol? " + (number != 0));
        System.out.println("Menggunakan operator NOT: " + !(number == 0));

        // - Rangkai beberapa operator NOT: buat variabel dengan !!isReady dan amati hasilnya
        boolean doubleNegative = !!isReady;
        System.out.println("Hasil !!isReady: " + doubleNegative); // Kembali ke true

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\n=== APLIKASI PRAKTIS ===");

        // Latihan 6: Gunakan unary operators dalam skenario praktis
        // - Buat variabel 'attempts' dimulai dari 0
        int attempts = 0;

        // - Simulasikan tiga percobaan login yang gagal dengan increment 'attempts' setiap kali
        // Print "Attempt: " + attempts setelah setiap increment
        attempts++;
        System.out.println("Attempt: " + attempts);
        attempts++;
        System.out.println("Attempt: " + attempts);
        attempts++;
        System.out.println("Attempt: " + attempts);

        // - Buat variabel 'lives' dimulai dari 3
        int lives = 3;

        // - Simulasikan kehilangan nyawa dalam game dengan decrement 'lives'
        // Print "Lives remaining: " + lives setelah setiap decrement
        lives--;
        System.out.println("Lives remaining: " + lives);
        lives--;
        System.out.println("Lives remaining: " + lives);
        lives--;
        System.out.println("Lives remaining: " + lives);

        // Latihan 7: Loop counters dengan increment/decrement
        // - Gunakan while loop yang berjalan 5 kali menggunakan post-increment
        // Buat variabel 'i' dimulai dari 1, kondisi: i <= 5, increment: i++
        System.out.println("\n-- Loop dengan post-increment --");
        int i = 1;
        while (i <= 5) {
            System.out.println("Loop counter: " + i);
            i++;
        }

        // - Gunakan while loop yang menghitung mundur dari 3 ke 1 menggunakan post-decrement
        // Buat variabel 'countdown' dimulai dari 3, kondisi: countdown > 0, decrement: countdown--
        System.out.println("\n-- Loop dengan post-decrement --");
        int countdown = 3;
        while (countdown > 0) {
            System.out.println("Countdown: " + countdown);
            countdown--;
        }

        // ===== SKENARIO MENANTANG =====
        System.out.println("\n=== SKENARIO MENANTANG ===");

        // Latihan 8: Skenario increment/decrement kompleks
        // - Buat variabel 'value' dengan nilai awal 5
        int value = 5;

        // - Prediksi: value++ (5, lalu jadi 6) + ++value (6 jadi 7, lalu 7) -> 5 + 7 = 12
        //   Nilai akhir value: 7
        int complex1 = value++ + ++value;
        // - Hitung dan simpan hasil dari: value++ + ++value
        // Print kedua hasil dan nilai akhir dari 'value'
        System.out.println("value++ + ++value = " + complex1);
        System.out.println("Nilai akhir value: " + value);

        // - Reset value ke 5, lalu hitung: --value + value--
        value = 5;
        // - Prediksi: --value (5 jadi 4, lalu 4) + value-- (4, lalu jadi 3) -> 4 + 4 = 8
        //   Nilai akhir value: 3
        int complex2 = --value + value--;
        // - Print kedua hasil dan nilai akhir dari 'value'
        System.out.println("--value + value-- = " + complex2);
        System.out.println("Nilai akhir value: " + value);

        // Latihan 9: Increment/Decrement dengan pemanggilan method
        // - Buat variabel 'score' dengan nilai 10
        int score = 10;

        // - Print hasil dari Math.max(++score, 12)
        // ++score: score jadi 11. Math.max(11, 12) hasilnya 12
        System.out.println("Math.max(++score, 12) hasilnya: " + Math.max(++score, 12));
        // Kemudian print nilai score saat ini
        System.out.println("Nilai score setelahnya: " + score);

        // - Reset score ke 10, lalu print hasil dari Math.max(score++, 12)
        score = 10;
        // score++: score tetap 10 saat dioperasikan. Math.max(10, 12) hasilnya 12.
        // Setelah operasi, score jadi 11.
        System.out.println("Math.max(score++, 12) hasilnya: " + Math.max(score++, 12));
        // Kemudian print nilai score saat ini
        System.out.println("Nilai score setelahnya: " + score);

        // - Komentari perbedaan perilaku yang Anda amati
        /*
         * Perbedaan:
         * ++score: score di-increment DULU menjadi 11, lalu nilai 11 itu yang dikirim ke method Math.max().
         * score++: nilai score yang sekarang (10) yang dikirim ke method Math.max(),
         * setelah itu baru score di-increment menjadi 11.
         */
    }
}