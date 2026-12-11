## Soal 1 — Tebak Output (`try`, `catch`, `finally`)

Perhatikan potongan kode berikut. Tuliskan output lengkap yang akan muncul di console saat program dijalankan, lalu jelaskan singkat apakah baris `"B"` ikut tercetak atau tidak beserta alasannya.

### Kode Program

```java
public class Soal1 {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};
        try {
            System.out.println("A");
            System.out.println(angka[3]);
            System.out.println("B");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");
        } finally {
            System.out.println("D");
        }
        System.out.println("E");
    }
}
```

### Output di Console

```text
A
C
D
E
```

### Penjelasan & Alasan

**Apakah baris `"B"` ikut tercetak?**  
**Tidak.**

**Alasan singkat:**
1. Array `angka` hanya memiliki 3 elemen dengan indeks yang valid dari `0` hingga `2` (`angka[0] = 10`, `angka[1] = 20`, `angka[2] = 30`).
2. Setelah mencetak `"A"`, baris `System.out.println(angka[3]);` mencoba mengakses indeks ke-3 yang berada di luar batas array, sehingga langsung memicu *exception* (`ArrayIndexOutOfBoundsException`).
3. Ketika *exception* terjadi di dalam blok `try`, eksekusi sisa baris di dalam blok `try` langsung dihentikan dan program melompat ke blok `catch` yang sesuai—sehingga baris `"B"` dilewati.
4. Program kemudian mengeksekusi blok `catch` (mencetak `"C"`), dilanjutkan blok `finally` yang selalu dijalankan dalam kondisi apa pun (mencetak `"D"`), dan terakhir mengeksekusi baris setelah struktur `try-catch-finally` (mencetak `"E"`).

---

## Soal 2 — Identifikasi Jenis Exception

Sebutkan nama class Exception di Java yang akan muncul pada masing-masing potongan kode berikut:
1. `int hasil = 15 / 0;`
2. `String nama = null; System.out.println(nama.length());`
3. `int nilai = Integer.parseInt("sepuluh");`
4. `int[] data = {1, 2}; System.out.println(data[5]);`

### Jawaban & Penjelasan

| No. | Potongan Kode | Nama Class Exception | Penjelasan Singkat |
| :---: | :--- | :--- | :--- |
| 1 | `int hasil = 15 / 0;` | **`ArithmeticException`** | Terjadi kesalahan pada operasi aritmatika, yaitu pembagian bilangan bulat dengan nol (`0`). |
| 2 | `String nama = null; System.out.println(nama.length());` | **`NullPointerException`** | Terjadi upaya memanggil method (`.length()`) pada variabel referensi objek (`nama`) yang bernilai `null`. |
| 3 | `int nilai = Integer.parseInt("sepuluh");` | **`NumberFormatException`** | Terjadi kegagalan saat mengonversi `String` (`"sepuluh"`) ke tipe data numerik karena format teksnya bukan angka yang valid. |
| 4 | `int[] data = {1, 2}; System.out.println(data[5]);` | **`ArrayIndexOutOfBoundsException`** | Terjadi pengaksesan indeks array ke-`5` yang berada di luar batas indeks valid array `data` (hanya memiliki indeks `0` dan `1`). |

---

## Soal 3 — Cari dan Perbaiki Bug (*Debugging*)

Kode di bawah ini bermaksud meminta input umur berupa angka secara berulang sampai valid. Namun terdapat 2 kesalahan pada kode tersebut. Temukan keduanya, jelaskan penyebabnya, lalu tulis versi perbaikannya.

```java
Scanner sc = new Scanner(System.in);
while (true) {
    try {
        System.out.print("Masukkan umur: ");
        int umur = sc.nextInt();
        System.out.println("Umur: " + umur);
        break;
    } catch (Exception e) {
        System.out.println("Terjadi error lain.");
    } catch (InputMismatchException e) {
        System.out.println("Harus berupa angka!");
    }
}
```

### 2 Kesalahan (*Bug*) & Penyebabnya

1. **Urutan blok `catch` terbalik (*Compile-time Error / Unreachable Catch Block*)**
   - **Penyebab:** `Exception` merupakan kelas induk (*superclass*) yang menangkap segala jenis *exception*, sedangkan `InputMismatchException` adalah kelas turunannya (*subclass*). Meletakkan `catch (Exception e)` di atas `catch (InputMismatchException e)` membuat blok kedua tidak akan pernah bisa dieksekusi (*unreachable code*), sehingga Java menolak melakukan kompilasi.
   - **Solusi:** Urutkan blok `catch` dari *exception* yang paling spesifik (`InputMismatchException`) ke yang paling umum (`Exception`).

2. **Buffer input `Scanner` tidak dibersihkan saat terjadi `InputMismatchException` (*Infinite Loop*)**
   - **Penyebab:** Ketika pengguna memasukkan teks (bukan angka), `sc.nextInt()` melemparkan `InputMismatchException`, tetapi token input yang salah tersebut **tidak ikut terhapus** dari buffer `Scanner`. Saat perulangan `while (true)` berlanjut ke iterasi berikutnya, `sc.nextInt()` langsung membaca sisa input salah yang sama terus-menerus tanpa menunggu input baru dari pengguna.
   - **Solusi:** Tambahkan `sc.nextLine();` (atau `sc.next();`) di dalam blok `catch (InputMismatchException e)` untuk mengosongkan buffer papan ketik sebelum meminta input ulang.

### Versi Kode Perbaikan

```java
import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();
                System.out.println("Umur: " + umur);
                break; 
            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.nextLine(); 
            } catch (Exception e) {
                System.out.println("Terjadi error lain.");
            }
        }

        sc.close();
    }
}
```

### Output di Console

```text
Masukkan umur: dua puluh
Harus berupa angka!
Masukkan umur: 20
Umur: 20
```

---

## Soal 4 — Penggunaan `throw` dan `throws`

Buatlah sebuah method `public static void tarikSaldo(int saldo, int jumlah) throws Exception` dengan ketentuan:
- Jika `jumlah <= 0`, lempar exception dengan pesan `"Jumlah penarikan harus lebih dari 0"`.
- Jika `jumlah > saldo`, lempar exception dengan pesan `"Saldo tidak mencukupi"`.
- Jika valid, tampilkan `"Penarikan berhasil. Sisa saldo: " + (saldo - jumlah)`.

Kemudian panggil method tersebut dari `main()` di dalam blok `try-catch` (uji dengan kasus gagal, misalnya `tarikSaldo(50000, 100000)`) dan tampilkan pesan error menggunakan `e.getMessage()`.

### Kode Program

```java
public class Soal4 {

    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }
        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }
        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

### Output di Console

```text
Error: Saldo tidak mencukupi
```

### Penjelasan Singkat

1. **Keyword `throws Exception` pada deklarasi method:** Menandakan bahwa method `tarikSaldo()` berpotensi melemparkan *checked exception* (`Exception`) yang wajib ditangani oleh pemanggilnya (`main()`).
2. **Keyword `throw new Exception(...)`:** Digunakan di dalam method untuk secara eksplisit menciptakan dan melontarkan objek pengecualian beserta pesan error spesifik ketika kondisi validasi (`jumlah <= 0` atau `jumlah > saldo`) tidak terpenuhi.
3. **Penanganan di `main()` dengan `try-catch`:** Saat `tarikSaldo(50000, 100000)` dipanggil, kondisi `jumlah > saldo` terpenuhi sehingga exception dilontarkan ke blok `catch (Exception e)` di `main()`, lalu pesan kesalahannya diambil dan dicetak melalui `e.getMessage()`.

---

## Soal 5 — Praktik Ngoding (*Multi-catch* + *Loop* + `finally`)

Buat program Java sederhana yang meminta user memasukkan dua bilangan bulat `a` dan `b` melalui `Scanner`, lalu menampilkan hasil pembagian `a / b`. Ketentuan:
1. Tangani jika user memasukkan bukan angka (`InputMismatchException`).
2. Tangani jika `b` bernilai `0` (`ArithmeticException`).
3. Gunakan `while (true)` agar user diminta mengulang input sampai pembagian berhasil.
4. Gunakan blok `finally` untuk mencetak `"--- Proses pengecekan selesai ---"` pada setiap percobaan.

### Kode Program

```java
import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan bulat a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan bulat b: ");
                int b = sc.nextInt();

                int hasil = a / b;
                System.out.println("Hasil pembagian a / b = " + hasil);
                break; 
            } catch (InputMismatchException e) {
                System.out.println("Input tidak valid! Harus berupa bilangan bulat.");
                sc.nextLine(); 
            } catch (ArithmeticException e) {
                System.out.println("Pembagian tidak valid! Nilai b tidak boleh 0.");
            } finally {
                System.out.println("--- Proses pengecekan selesai ---\n");
            }
        }

        sc.close();
    }
}
```

### Output di Console

```text
Masukkan bilangan bulat a: sepuluh
Input tidak valid! Harus berupa bilangan bulat.
--- Proses pengecekan selesai ---

Masukkan bilangan bulat a: 20
Masukkan bilangan bulat b: 0
Pembagian tidak valid! Nilai b tidak boleh 0.
--- Proses pengecekan selesai ---

Masukkan bilangan bulat a: 20
Masukkan bilangan bulat b: 4
Hasil pembagian a / b = 5
--- Proses pengecekan selesai ---
```

### Penjelasan Singkat

1. **Perulangan `while (true)` dan `break`:** Program terus meminta input ulang selama masih terjadi error, dan baru berhenti (`break`) ketika operasi `a / b` berhasil dijalankan tanpa *exception*.
2. **Multi-catch (`InputMismatchException` & `ArithmeticException`):**
   - `InputMismatchException` menangkap kesalahan ketika pengguna mengetikkan huruf/karakter selain bilangan bulat, disertai `sc.nextLine()` untuk membersihkan buffer `Scanner` agar tidak terjadi *infinite loop*.
   - `ArithmeticException` menangkap kesalahan pembagian bilangan bulat dengan nol (`b = 0`).
3. **Blok `finally`:** Selalu dieksekusi di akhir setiap iterasi perulangan—baik saat terjadi error maupun saat pembagian berhasil dan bertemu perintah `break`—sehingga pesan `"--- Proses pengecekan selesai ---"` selalu tercetak pada setiap percobaan.