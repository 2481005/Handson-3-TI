public class BooleanOperationsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Boolean
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * operator boolean, operasi logika, dan evaluasi short-circuit.
         */

        // ===== OPERATOR BOOLEAN DASAR =====
        System.out.println("=== OPERATOR BOOLEAN DASAR ===");

        // Latihan 1: Berlatih operator AND (&&)
        // - Buat variabel boolean: isLoggedIn = true, hasPermission = false
        boolean isLoggedIn = true;
        boolean hasPermission = false;

        // - Gunakan operator AND untuk mengecek apakah user bisa akses admin panel (kedua kondisi harus true)
        boolean canAccessAdmin = isLoggedIn && hasPermission;
        System.out.println("Can access admin: " + canAccessAdmin); // false

        // - Test keempat kombinasi operator AND:
        System.out.println("true && true = " + (true && true));
        System.out.println("true && false = " + (true && false));
        System.out.println("false && true = " + (false && true));
        System.out.println("false && false = " + (false && false));

        // Latihan 2: Berlatih operator OR (||)
        // - Buat variabel boolean: isWeekend = false, isHoliday = true
        boolean isWeekend = false;
        boolean isHoliday = true;

        // - Gunakan operator OR untuk mengecek apakah hari libur (salah satu kondisi bisa true)
        boolean isDayOff = isWeekend || isHoliday;
        System.out.println("Is day off: " + isDayOff); // true

        // - Test keempat kombinasi operator OR:
        System.out.println("true || true = " + (true || true));
        System.out.println("true || false = " + (true || false));
        System.out.println("false || true = " + (false || true));
        System.out.println("false || false = " + (false || false));

        // Latihan 3: Berlatih operator NOT (!)
        // - Buat variabel boolean: isRaining = true
        boolean isRaining = true;

        // - Gunakan operator NOT untuk membuat variabel 'isSunny'
        boolean isSunny = !isRaining;
        System.out.println("Is sunny: " + isSunny); // false

        // - Terapkan operator NOT dua kali (!(!isRaining)) dan amati hasilnya
        System.out.println("Double NOT on isRaining: " + (!(!isRaining))); // true

        // - Gunakan NOT dengan perbandingan: !(5 > 3) dan jelaskan hasilnya
        // 5 > 3 adalah true, NOT nya jadi false
        System.out.println("!(5 > 3): " + !(5 > 3)); // false

        // ===== EKSPRESI BOOLEAN GABUNGAN =====
        System.out.println("\n=== EKSPRESI BOOLEAN GABUNGAN ===");

        // Latihan 4: Gabungkan beberapa operator boolean
        // - Buat variabel untuk evaluasi siswa
        boolean attendanceGood = true;
        boolean gradesHigh = false;
        boolean behaviorGood = true;

        // - Buat ekspresi untuk "siswa outstanding": attendanceGood && gradesHigh && behaviorGood
        boolean outstanding = attendanceGood && gradesHigh && behaviorGood;
        System.out.println("Siswa outstanding: " + outstanding); // false

        // - Buat ekspresi untuk "siswa memuaskan": attendanceGood && (gradesHigh || behaviorGood)
        boolean memuaskan = attendanceGood && (gradesHigh || behaviorGood);
        System.out.println("Siswa memuaskan: " + memuaskan); // true

        // - Buat ekspresi untuk "perlu perbaikan": !attendanceGood || !behaviorGood
        boolean perluPerbaikan = !attendanceGood || !behaviorGood;
        System.out.println("Siswa perlu perbaikan: " + perluPerbaikan); // false

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\n=== APLIKASI PRAKTIS ===");

        // Latihan 5: Sistem kontrol akses
        // - Buat variabel untuk sistem keamanan
        boolean hasKeyCard = true;
        boolean knowsPassword = false;
        boolean isAuthorizedTime = true;
        boolean isEmergency = false;

        // - Buat logika untuk akses normal: hasKeyCard && knowsPassword && isAuthorizedTime
        boolean aksesNormal = hasKeyCard && knowsPassword && isAuthorizedTime;
        System.out.println("Akses normal: " + aksesNormal); // false

        // - Buat logika untuk akses darurat: isEmergency || (hasKeyCard && isAuthorizedTime)
        boolean aksesDarurat = isEmergency || (hasKeyCard && isAuthorizedTime);
        System.out.println("Akses darurat: " + aksesDarurat); // true

        // - Buat logika untuk akses ditolak: !(akses normal OR akses darurat)
        boolean aksesDitolak = !(aksesNormal || aksesDarurat);
        System.out.println("Akses ditolak: " + aksesDitolak); // false

        // Latihan 6: Pengambilan keputusan berdasarkan cuaca
        // - Buat variabel kondisi cuaca
        isRaining = false;
        boolean isSnowing = true;
        int temperature = -5;
        boolean isCloudy = true;

        // - Tentukan apakah cuaca bagus untuk aktivitas outdoor
        // Cuaca bagus: tidak hujan AND tidak salju AND suhu > 0
        boolean cuacaBagus = !isRaining && !isSnowing && (temperature > 0);
        System.out.println("Cuaca bagus untuk outdoor: " + cuacaBagus); // false

        // - Tentukan apakah Anda butuh payung: isRaining OR (isCloudy AND temperature > 20)
        boolean butuhPayung = isRaining || (isCloudy && temperature > 20);
        System.out.println("Butuh payung: " + butuhPayung); // false

        // - Tentukan apakah jalan mungkin berbahaya: isSnowing OR (isRaining AND temperature < 5)
        boolean jalanBerbahaya = isSnowing || (isRaining && temperature < 5);
        System.out.println("Jalan berbahaya: " + jalanBerbahaya); // true

        // ===== EVALUASI SHORT-CIRCUIT =====
        System.out.println("\n=== EVALUASI SHORT-CIRCUIT ===");

        // Latihan 7: Demonstrasikan perilaku short-circuit dengan AND
        // - Buat variabel: a = 5, b = 0
        int a = 5;
        int b = 0;

        // - Buat ekspresi boolean: (b != 0) && (a / b > 2)
        // Ini TIDAK seharusnya menyebabkan division by zero karena evaluasi short-circuit
        boolean safeAnd = (b != 0) && (a / b > 2);
        System.out.println("(b != 0) && (a / b > 2): " + safeAnd); // false, no error

        // - Buat ekspresi lain: (b == 0) || (a / b > 2)
        // Ini juga TIDAK seharusnya menyebabkan division by zero karena evaluasi short-circuit
        boolean safeOr = (b == 0) || (a / b > 2);
        System.out.println("(b == 0) || (a / b > 2): " + safeOr); // true, no error

        // - Jelaskan dalam komentar mengapa ekspresi ini aman
        /*
         * Penjelasan:
         * Karena short-circuit evaluation, jika kondisi pertama pada AND false,
         * kondisi kedua tidak dievaluasi sehingga tidak terjadi pembagian dengan nol.
         * Begitu juga untuk OR, jika kondisi pertama true,
         * kondisi kedua tidak dievaluasi.
         */

        // Latihan 8: Short-circuit dengan pemanggilan method (simulasi)
        // - Buat variabel untuk simulasi operasi mahal
        boolean expensiveCheck1 = false;
        boolean expensiveCheck2 = true;

        // - Simulasikan AND short-circuit: expensiveCheck1 && expensiveCheck2
        // Karena expensiveCheck1 false, expensiveCheck2 tidak dicek (method2 tidak dipanggil)
        System.out.println("expensiveCheck1 && expensiveCheck2: " + (expensiveCheck1 && expensiveCheck2));
        // Method pertama dicek, method kedua TIDAK dicek

        // - Simulasikan OR short-circuit: expensiveCheck2 || expensiveCheck1
        // Karena expensiveCheck2 true, expensiveCheck1 tidak dicek (method1 tidak dipanggil)
        System.out.println("expensiveCheck2 || expensiveCheck1: " + (expensiveCheck2 || expensiveCheck1));
        // Method pertama dicek, method kedua TIDAK dicek
    }
}

