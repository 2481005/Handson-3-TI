public class OperatorPrecedencePractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operator Precedence
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk memahami
         * operator precedence, associativity, dan cara mengontrol urutan evaluasi.
         */

        // ===== PRECEDENCE OPERATOR ARITMATIKA =====
        System.out.println("=== PRECEDENCE OPERATOR ARITMATIKA ===");

        // Latihan 1: Precedence aritmatika dasar
        // - Buat variabel: a = 10, b = 5, c = 2
        int a = 10, b = 5, c = 2;

        // - Hitung hasil dari: a + b * c
        // Prediksi: b*c=10, lalu a+10=20, jadi hasilnya 20
        int result1 = a + b * c;
        System.out.println("a + b * c = " + result1); // Prediksi 20, hasil 20

        // - Hitung hasil dari: (a + b) * c
        // Prediksi: (10+5)=15, 15*2=30, lebih besar dari sebelumnya
        int result2 = (a + b) * c;
        System.out.println("(a + b) * c = " + result2); // Prediksi 30, hasil 30

        // - Hitung hasil dari: a * b + c / 2
        // Urutan: a*b=50, c/2=1 (integer division), total=51
        int result3 = a * b + c / 2;
        System.out.println("a * b + c / 2 = " + result3); // 51

        // - Hitung hasil dari: a / b + c * 2
        // Step: a/b=2 (integer div), c*2=4, total=6
        int result4 = a / b + c * 2;
        System.out.println("a / b + c * 2 = " + result4); // 6

        // ===== PRECEDENCE PERBANDINGAN DAN ARITMATIKA =====
        System.out.println("\n=== PRECEDENCE PERBANDINGAN DAN ARITMATIKA ===");

        // Latihan 2: Mencampur operator aritmatika dan perbandingan
        int x = 15, y = 10, z = 20;

        // - Evaluasi: x + y > z - 5
        // Urutan: x+y=25, z-5=15, lalu 25>15 true
        boolean res1 = x + y > z - 5;
        System.out.println("x + y > z - 5: " + res1); // true

        // - Evaluasi: x > y + z / 4
        // Urutan: z/4=5, y+5=15, lalu x=15 >15 false
        boolean res2 = x > y + z / 4;
        System.out.println("x > y + z / 4: " + res2); // false

        // - Evaluasi: (x + y) > (z - 5) && x < z
        // (15+10)=25 > (20-5)=15 true, x<z (15<20) true, jadi true && true = true
        boolean res3 = (x + y) > (z - 5) && x < z;
        System.out.println("(x + y) > (z - 5) && x < z: " + res3); // true

        // - Buat ekspresi kompleks: x * 2 + y > z && y < x + 5
        // x*2=30 + y=10 total 40 > z=20 true, y=10 < x+5=20 true, jadi true && true = true
        boolean res4 = x * 2 + y > z && y < x + 5;
        System.out.println("x * 2 + y > z && y < x + 5: " + res4); // true

        // ===== PRECEDENCE OPERATOR LOGIKA =====
        System.out.println("\n=== PRECEDENCE OPERATOR LOGIKA ===");

        boolean p = true, q = false, r = true;

        // - Evaluasi: p && q || r
        // && dulu, p&&q=false, lalu false||r=true jadi true
        boolean logic1 = p && q || r;
        System.out.println("p && q || r = " + logic1); // true

        // - Evaluasi: p || q && r
        // && dulu, q&&r=false, p||false=true
        boolean logic2 = p || q && r;
        System.out.println("p || q && r = " + logic2); // true

        // - Evaluasi: !p && q || r
        // ! dulu, !p=false, lalu false&&q=false, false||r=true
        boolean logic3 = !p && q || r;
        System.out.println("!p && q || r = " + logic3); // true

        // - Gunakan tanda kurung untuk mengubah evaluasi: p && (q || r)
        // q||r=true, p&&true=true
        boolean logic4 = p && (q || r);
        System.out.println("p && (q || r) = " + logic4); // true

        // Bandingkan p && q || r sudah di atas (true)

        // ===== TIPE OPERATOR CAMPURAN =====
        System.out.println("\n=== TIPE OPERATOR CAMPURAN ===");

        int num1 = 25, num2 = 15, num3 = 30;

        // - Evaluasi: num1 > num2 + 5 && num3 / 2 < num1
        // num2+5=20, num1>20 true, num3/2=15 < 25 true, true&&true = true
        boolean mixed1 = num1 > num2 + 5 && num3 / 2 < num1;
        System.out.println("num1 > num2 + 5 && num3 / 2 < num1: " + mixed1); // true

        // - Evaluasi: num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10
        // Step:
        // num1+num2=40 >30 true
        // num3-num1=5 <10 true
        // num2>10 true
        // AND dulu: true && true = true
        // OR: true || true = true
        boolean mixed2 = num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10;
        System.out.println("num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10: " + mixed2); // true

        // - Gunakan tanda kurung untuk memaksa evaluasi berbeda:
        // (num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10
        // (true || true) && true => true && true = true
        boolean mixed3 = (num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10;
        System.out.println("(num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10: " + mixed3); // true

        // Hasil sama, karena num2>10 tetap true

        // ===== UNARY OPERATORS DAN PRECEDENCE =====
        System.out.println("\n=== UNARY OPERATORS DAN PRECEDENCE ===");

        int value = 8;

        // - Evaluasi: ++value * 2
        // ++value dulu jadi 9, lalu 9*2=18
        int unary1 = ++value * 2;
        System.out.println("++value * 2 = " + unary1); // 18

        // - Reset value ke 8, lalu evaluasi: value++ * 2
        value = 8;
        // value++ pake nilai 8 dulu, lalu tambah 1, 8*2=16
        int unary2 = value++ * 2;
        System.out.println("value++ * 2 = " + unary2); // 16

        // - Reset value ke 8, lalu evaluasi: 2 * ++value
        value = 8;
        // ++value jadi 9, 2*9=18
        int unary3 = 2 * ++value;
        System.out.println("2 * ++value = " + unary3); // 18

        // - Reset value ke 8, lalu evaluasi: -value + 10
        // Unary minus dulu jadi -8 + 10 = 2
        value = 8;
        int unary4 = -value + 10;
        System.out.println("-value + 10 = " + unary4); // 2

        // ===== PRECEDENCE OPERATOR ASSIGNMENT =====
        System.out.println("\n=== PRECEDENCE OPERATOR ASSIGNMENT ===");

        a = 5; b = 10;

        // - Evaluasi dan jelaskan: a += b * 2
        // b*2=20, lalu a = a + 20 = 25
        a += b * 2;
        System.out.println("a += b * 2 -> a = " + a); // 25

        // - Reset a ke 5, lalu evaluasi: a *= b + 3
        a = 5;
        // b+3=13, a=5*13=65
        a *= b + 3;
        System.out.println("a *= b + 3 -> a = " + a); // 65

        // - Evaluasi: a = b > 5 ? b * 2 : b / 2
        // b=10 >5 true, jadi a=b*2=20
        a = b > 5 ? b * 2 : b / 2;
        System.out.println("a = b > 5 ? b * 2 : b / 2 -> a = " + a); // 20

        // ===== TANDA KURUNG DAN OVERRIDE PRECEDENCE =====
        System.out.println("\n=== TANDA KURUNG DAN OVERRIDE PRECEDENCE ===");

        a = 8; b = 4; c = 2; int d = 6;

        // - Bandingkan hasil dari: a + b * c - d dan (a + b) * (c - d)
        // a + b * c - d = 8 + (4*2) - 6 = 8 + 8 - 6 = 10
        int calc1 = a + b * c - d;
        System.out.println("a + b * c - d = " + calc1); // 10

        // (a + b) * (c - d) = (8 + 4) * (2 - 6) = 12 * (-4) = -48
        int calc2 = (a + b) * (c - d);
        System.out.println("(a + b) * (c - d) = " + calc2); // -48

        // - Bandingkan hasil dari: a > b && c < d || a == b dan a > b && (c < d || a == b)
        // Tanpa kurung:
        // a> b (8>4) true
        // c< d (2<6) true
        // a==b (8==4) false
        // a> b && c < d = true && true = true
        // true || false = true
        boolean logicNoParen = a > b && c < d || a == b;
        System.out.println("a > b && c < d || a == b = " + logicNoParen); // true

        // Dengan kurung:
        // c< d || a==b = true || false = true
        // a> b && (true) = true && true = true
        boolean logicWithParen = a > b && (c < d || a == b);
        System.out.println("a > b && (c < d || a == b) = " + logicWithParen); // true

        // - Buat ekspresi nested kompleks menggunakan beberapa level tanda kurung
        // ((a + b) * c) / (d - 2) > (a - b)
        // (8+4)=12, 12*2=24
        // d-2=6-2=4
        // 24 /4=6
        // a-b=8-4=4
        // 6>4 true
        boolean nested = ((a + b) * c) / (d - 2) > (a - b);
        System.out.println("((a + b) * c) / (d - 2) > (a - b) = " + nested); // true
    }
}

