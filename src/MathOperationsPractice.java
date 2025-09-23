class MathOperationsPractice {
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
        int num1= 25;
        int num2= 4;

        // - Hitung dan simpan hasil penjumlahan num1 dan num2
        int hasil = num1 + num2;

        // - Hitung dan simpan hasil pengurangan num1 dan num2
        int hasil2 = num1-num2;

        // - Hitung dan simpan hasil perkalian num1 dan num2
        int hasil3 = num1*num2;

        // - Hitung dan simpan hasil pembagian num1 dibagi num2 (pembagian integer)
        int hasil4 = num1/num2;

        // - Hitung dan simpan sisa bagi num1 dibagi num2 (modulus)
        int hasil5 = num1%num2;

        // - Print semua hasil dengan label yang deskriptif
        System.out.println("1.Hasil Penjumlahan: "+hasil);
        System.out.println("2.Hasil Pengurangan: " + hasil2);
        System.out.println("3.Hasil Perkalian: " + hasil3);
        System.out.println("4.Hasil Pembagian: " + hasil4);
        System.out.println("5.Hasil Sisa Bagi: " + hasil5);

        // ===== PEMBAGIAN INTEGER VS FLOATING-POINT =====
        System.out.println("\\n=== PEMBAGIAN INTEGER VS FLOATING-POINT ===");
        // Latihan 2: Jelajahi berbagai jenis pembagian
        // - Lakukan pembagian integer: 17 / 5 dan simpan hasilnya
        int num3 =17;
        int num4 =5;
        int hasil6 = num3/num4;

        // - Lakukan pembagian floating-point: 17.0 / 5 dan simpan hasilnya
        float num5 =  17.0F;
        float num7 = 5;
        float hasil7 = num5/num7;

        // - Konversi integer ke double sebelum pembagian: (double)17 / 5 dan simpan hasilnya
        double hasilfloat =(double)17/5;
        // - Print ketiga hasil pembagian dan amati perbedaannya
        System.out.println("Hasil Pembagian Integer: "+ hasil6);
        System.out.println("Hasil Pembagian Float: "+ hasil7);
        System.out.println("Hasil Pembagian Double: "+ hasilfloat);

        // ===== KALKULASI PRAKTIS =====
        System.out.println("\\n=== KALKULASI PRAKTIS ===");

        // Latihan 3: Selesaikan masalah dunia nyata menggunakan operator aritmatika
        // - Hitung luas persegi panjang dengan panjang 12.5 dan lebar 8.3
        double p  = 12.5;
        double l =  8.3;

        // - Hitung keliling persegi panjang yang sama
        double keliling = p*l;

        // - Hitung total harga: 3 barang dengan harga $15.99 masing-masing, dengan pajak 8%
        double totalharga3barang = 15.99*3;
        double pajak = (0.08*totalharga3barang);
        double total= totalharga3barang + pajak;

        // - Konversi suhu dari Celsius ke Fahrenheit menggunakan rumus: F = (C * 9/5) + 32
        // Gunakan Celsius = 25
        double celcius = 25;
        double fahrenheit = (celcius * 9/5)+32;;

        // - Hitung berapa minggu penuh dalam 50 hari dan berapa hari sisanya
        int hari = 50;
        int minggu = hari/7;
        int sisahari = 50%7;

        // - Print semua kalkulasi dengan label dan format yang sesuai
        System.out.println("Hasil Keliling: " + keliling);
        System.out.println("Hasil Total Harga 3 Barang: " + total);
        System.out.println("Hasil Konversi dari C ke F : " + fahrenheit);
        System.out.println("Hasil Sisa Hari dalam 50 Hari : " + sisahari);

        // ===== KALKULASI KOMPLEKS =====
        System.out.println("\\n=== KALKULASI KOMPLEKS ===");

        // Latihan 4: Berlatih ekspresi matematika yang kompleks
        // - Hitung jarak menggunakan rumus: jarak = kecepatan * waktu
        // Gunakan kecepatan = 65.5 km/jam dan waktu = 2.75 jam
        double kecepatan = 65.5;
        double waktu = 2.75;
        double jarak = kecepatan*waktu;

        // - Hitung bunga majemuk menggunakan rumus sederhana: jumlah = pokok * (1 + suku_bunga) ^ waktu
        // Gunakan Math.pow() untuk perpangkatan
        // pokok = 1000, suku_bunga = 0.05 (5%), waktu = 3 tahun
        double pokok=1000;
        double sukuBunga= 0.05;
        int tahun = 3;
        double bunga=pokok*Math.pow((1+sukuBunga),tahun);

        // - Hitung rata-rata dari lima nilai ujian: 85, 92, 78, 96, 88
        int u1=85, u2=92, u3=78,u4=78,u5=88;
        double rataRata=(u1+u2+u3+u4+u5)/5.0;

        // - Print semua hasil dengan format yang proper (pertimbangkan menggunakan String.format())
        System.out.println("Hasil Jarak: " + jarak);
        System.out.println("Bunga Setelah 3 Tahun: " +bunga);
        System.out.println("Rata-rata: "+ rataRata);
    }
}


