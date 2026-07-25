# Inventaris Barang — Ultra Modern V3 (Glassmorphism)

Aplikasi manajemen inventaris barang dengan estetika **Ultra Modern V3**. Menggabungkan tren desain terbaru seperti **Glassmorphism** dan **Dynamic Mesh Gradient** untuk pengalaman pengguna yang premium.

Disiapkan oleh **Kukuh Yudhistiro, S.Kom., M.Kom.** — 2026

---

## 🚀 Fitur Utama V3

| Fitur | Keterangan | Preview |
|-------|------------|---------|
| **Daftar Barang** | LazyColumn dengan *Glass Cards*, pencarian real-time, dan badge stok neon. | ![Daftar](screenshots/daftarbarang.png) |
| **Pencarian** | Filter barang secara instan dengan UI yang bersih. | ![Search](screenshots/search.png) |
| **Detail Barang** | Layout premium dengan *Highlight Info Cards* dan deskripsi produk yang elegan. | ![Detail](screenshots/detailbarang.png) |
| **Tambah Barang** | Form input modern dengan fitur upload gambar dari galeri. | ![Tambah](screenshots/tambahbarang.png) |
| **Sunting Data** | Mengubah informasi barang yang sudah ada dengan mudah. | ![Edit](screenshots/edit.png) |
| **Glassmorphism UI** | Kartu barang semi-transparan dengan border bercahaya (*glow borders*). | ![Glass](screenshots/daftarbarang.png) |
| **Mesh Gradient** | Latar belakang dinamis dengan efek *blurred blobs* (Indigo & Cyan). | ![Mesh](screenshots/daftarbarang.png) |

---

## 🛠 Teknologi & Konsep

- **Jetpack Compose**: Deklaratif UI dengan kustomisasi tingkat lanjut.
- **Glassmorphism Design**: Implementasi transparansi, blur, dan border pantulan cahaya.
- **Mesh Gradients**: Rendering lingkaran gradien terbiaskan menggunakan Compose `Canvas` & `Brush`.
- **Navigation Compose**: NavHost & NavController untuk transisi antar screen yang mulus.
- **Material 3**: Theming modern dengan dukungan Dynamic Color.

---

## 📂 Struktur Folder

```
InventarisBarang/
├── app/src/main/
│   ├── java/com/example/inventarisbarang/
│   │   ├── MainActivity.kt                    ← Root with MeshBackground
│   │   ├── model/Barang.kt                    ← Data class
│   │   ├── data/BarangRepository.kt            ← CRUD Logic
│   │   ├── navigation/AppNavigation.kt         ← Router
│   │   ├── screen/
│   │   │   ├── DaftarBarangScreen.kt           ← Glass List Screen
│   │   │   ├── DetailBarangScreen.kt           ← Premium Detail Screen
│   │   │   └── TambahBarangScreen.kt           ← Modern Form Screen
│   │   └── ui/theme/
│   │       └── Theme.kt                       ← Ultra Modern Theme & Mesh Logic
```

---

## 📦 Dependencies

- **Compose BOM**: 2024.12.01
- **Navigation Compose**: 2.8.5
- **Coil Compose**: 2.7.0 (Async Image Loading)
- **Gson**: 2.11.0 (JSON Helper)
- **Material3**: UI Components

---

## Cara Membuka Project

1. Buka **Android Studio** (Koala ke atas)
2. Pilih **File → Open** → `InventarisBarang/`
3. Tunggu Gradle sync
4. Klik **Run ▶** dan nikmati tampilan **Ultra Modern V3**!
