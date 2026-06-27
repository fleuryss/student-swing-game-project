# Simple Tic-Tac-Toe Game with Java Swing, Login, and Statistics

## Student Information
Name: Jonathan J. S. Pamunsu
Student ID: 5026251179
Class: E

## Project Description
Mini project ini adalah game simple TicTacToe menggunakan Java Swing.
Permainan ini dilakukan pada board 3x3, dengan bergiliran (user dan komputer).
Komputer menjalankan gilirannya secara random.
Game ini termasuk login, statistik, dan top 5 skor oleh user.

## Features
- Login dengan database
- Main Tic-Tac-Toe menggunakan Swing GUI
- Rekam menang, kalah, seri, dan skor
- Tampilkan statistik personal
- Tampilkan top 5 pengeskor menggunakan JTable

## Database
Database menggunakan MySQL

## How To Create Database
1. Pastikan *service* MySQL telah aktif (berjalan pada port 3308 untuk saya).
2. Buka MySQL Workbench
3. Eksekusi atau impor file `schema.sql` yang berada di dalam folder `database/` proyek ini.
4. Script tersebut akan otomatis membuat database `game_project`, tabel `players`, beserta 5 akun uji coba default sebagai berikut:
   * **Username:** `student1` hingga `student5`
   * **Password:** `12345` (untuk semua akun default)

## How to Run
1. Buat database.
2. Impor schema.sql.
3. Buka project Java.
4. Tambahkan driver JDBC.
5. Konfigurasi DatabaseManager.java.
6. Jalankan Main.java.

## Class Explanation

### Main:
Titik masuk awal program yang bertugas meluncurkan antarmuka `LoginFrame` ke memori.

### DatabaseManager:
Mengelola pemuatan driver JDBC dan menyediakan objek `Connection` aktif ke database MySQL.

### Player:
Class Model yang berfungsi sebagai wadah penampung data profil dan statistik pemain.

### PlayerService:
Pusat logika database yang menangani query pemrosesan login, pembaruan data statistik setelah pertandingan (Menang +10, Kalah +0, Draw +3), serta pengambilan data klasemen Top 5.

### GameLogic:
Class yang berfungsi sebagai otak yang memproses manipulasi papan 3x3, validasi langkah sah, kalkulasi pola kemenangan, kondisi seri, serta pergerakan acak komputer.

### LoginFrame:
Jendela GUI untuk menangkap input kredensial user serta menampilkan pesan kesalahan jika autentikasi gagal.

### MainMenuFrame:
Layar utama setelah login yang mengarahkan user ke berbagai fitur permainan atau keluar secara aman.

### GameFrame:
Tampilan visual arena permainan Tic-Tac-Toe yang mengaitkan interaksi klik tombol pengguna dengan aturan di `GameLogic`.

### StatisticsFrame:
Jendela pop-up visual untuk menampilkan rincian riwayat menang, kalah, seri, dan total skor milik akun pengguna aktif.

### TopScorersFrame:
Tampilan pop-up tabel klasemen yang memetakan daftar susunan 5 pemain terbaik ke dalam komponen `JTable`.

## Screenshots
![alt text](game-window.png)
![alt text](login-window.png)
![alt text](main-menu.png)
![alt text](top-scorers-window.png)

## Video Link
YouTube: https://youtu.be/PcFX9Y_EAPk