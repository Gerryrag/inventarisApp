# Rencana Inventaris V3: Dynamic Mesh Background

Rencana ini bertujuan untuk mengganti latar belakang aplikasi yang statis menjadi latar belakang **Mesh Gradient** yang dinamis dan modern, melengkapi tema Glassmorphism yang sudah ada.

## Proposed Changes

### 1. [Theme & Background](file:///D:/Semester 6/Pemrograman Mobile/InventarisBarang/app/src/main/java/com/example/inventarisbarang/ui/theme/Theme.kt) [MODIFY]
- Menambahkan Composable `MeshBackground` yang merender beberapa lingkaran gradien terbiaskan (*blurred blobs*) di latar belakang.
- Menggunakan warna yang konsisten dengan tema Indigo & Cyan.

### 2. [Main Activity](file:///D:/Semester 6/Pemrograman Mobile/InventarisBarang/app/src/main/java/com/example/inventarisbarang/MainActivity.kt) [MODIFY]
- Membungkus `AppNavigation` dengan `MeshBackground` agar seluruh screen memiliki latar belakang yang sama secara konsisten.
- Menyesuaikan `Surface` agar transparan sehingga latar belakang mesh terlihat jelas.

## Verification Plan

### Automated Tests
- Menjalankan `gradle_build` untuk memastikan tidak ada error pada penambahan elemen grafis baru.

### Manual Verification
- Memastikan konten aplikasi (teks, kartu) tetap terbaca dengan jelas (*high contrast*) di atas latar belakang mesh.
- Memeriksa apakah latar belakang mesh terlihat konsisten saat berpindah antar screen.
