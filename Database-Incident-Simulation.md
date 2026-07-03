# PR Database Incident Simulation

Nama : Muhammad Risjad Shidqi Febian
NPK : 74525
Kelas : MT Data and Technology 25

---

## Apa Itu Database Incident Simulation ?

**Database Incident Simulation** adalah sebuah proses untuk melakukan simulasi insiden atau gangguan pada database dalam lingkungan yang terkontrol untuk menguji kesiapan sistem, tim, dan prosedur penanganan insiden.

Tujuan dari Database Incident Simulation ini adalah untuk memastikan bahwa saat insiden ini benar benar terjadi di lingkungan production, tim dan masing masing individu dapat mendeteksi, meresponse, memulihkan, dan menganalisis penyebabnya dengan cepat sehingga dampaknya terhadap bisnis menjadi minimal.

1. Menguji DRP (Disaster Recovery Plan)

- DRP (Disaster Recovery Plan) -> Dokumen rencana untuk memulihkan kembali infrastruktur layanan teknologi setelah terjadi bencana.

2. Mengukur RTO dan RPO

- RTO (Recovery Time Objective) -> Berapa lama sistem boleh down.
- RPO (Recovery Point Objective) -> Berapa banyak data yang boleh hilang.

3. Menguji monitoring dan sop saat terjadi insiden

## Use Case Finance

Di industri finance, database adalah salah satu aset paling kritikal karena menyimpan semua transaksi yang terjadi. Satu insiden kecil bisa menyebabkan gangguan operasional yang nantinya menyebabkan kerugian finansial, pelanggaran regulasi, dan hilangnya trust pelanggan.

Contoh Insiden :

1. Database down
2. Data Corruption

## Cara Antisipasi

Karena sektor keuangan diharapakn untuk availibility dan integrity data yang sangat tinggi, ada beberapa hal yang harus diterapkan :

1. High availibility
2. Backup berlapis
3. Monitoring real time
4. Disaster Ricover Site di lokasi yang berbeda untuk menghadapi bencana skala besar.
5. Least Privilege Access sehingga setiap account hanya memiliki hak yang benar diperlukan
6. Audit Logging untuk melacak aktivitas penting
7. Routine Incident Simulation agar tim terbiasa menghadapi kegagalam sistem.
