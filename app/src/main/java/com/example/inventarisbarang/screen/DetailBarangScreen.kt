package com.example.inventarisbarang.screen

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.inventarisbarang.data.BarangRepository
import com.example.inventarisbarang.ui.theme.AppGradients
import kotlinx.coroutines.launch

/**
 * DetailBarangScreen menampilkan informasi lengkap satu barang.
 *
 * Analogi: Seperti halaman produk di Tokopedia —
 * menampilkan foto besar, nama, kategori, harga, stok,
 * SKU, berat, status ketersediaan, dan deskripsi lengkap.
 *
 * Layout:
 * ┌─────────────────────────────────────────────┐
 * │  [←] Detail Barang              [⋮]         │ ← TopAppBar
 * ├─────────────────────────────────────────────┤
 * │  ┌─────────────────────────────────────┐    │
 * │  │                                     │    │
 * │  │          GAMBAR BESAR               │    │ ← 220dp tinggi
 * │  │                                     │    │
 * │  └─────────────────────────────────────┘    │
 * │                                             │
 * │  Tas Ransel Premium                         │ ← Nama
 * │  Kategori: Aksesoris                        │ ← Kategori
 * │                                             │
 * │  ┌─────────────────────────────────────┐    │
 * │  │ Harga          Rp245.000            │    │
 * │  │─────────────────────────────────────│    │
 * │  │ Stok           24 unit              │    │ ← Info Card
 * │  │─────────────────────────────────────│    │
 * │  │ SKU            AKS-2024-001         │    │
 * │  │─────────────────────────────────────│    │
 * │  │ Berat          0.8 kg               │    │
 * │  │─────────────────────────────────────│    │
 * │  │ Status         [Tersedia]           │    │
 * │  └─────────────────────────────────────┘    │
 * │                                             │
 * │  ┌─────────────────────────────────────┐    │
 * │  │ Deskripsi                           │    │ ← Deskripsi Card
 * │  │ Tas ransel premium berbahan...      │    │
 * │  └─────────────────────────────────────┘    │
 * │                                             │
 * │  ┌──────────┐  ┌──────────┐                 │
 * │  │  ✎ Edit  │  │  🗑 Hapus │                 │ ← Action Buttons
 * │  └──────────┘  └──────────┘                 │
 * │                                             │
 * │  ┌──────────────────────────────────────┐   │
 * │  │  Snackbar: "Barang berhasil dihapus" │   │ ← Snackbar
 * │  └──────────────────────────────────────┘   │
 * └─────────────────────────────────────────────┘
 *
 * @param navController Controller navigasi untuk berpindah screen
 * @param barangId ID barang yang ingin ditampilkan detailnya
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailBarangScreen(
    navController: NavHostController,
    barangId: Long
) {
    val context = LocalContext.current
    val repository = remember { BarangRepository(context) }

    // State: data barang yang ditampilkan
    var barang by remember { mutableStateOf(repository.getBarangById(barangId)) }

    // State: apakah dialog konfirmasi hapus sedang ditampilkan
    var showDeleteDialog by remember { mutableStateOf(false) }

    // SnackbarHostState untuk menampilkan pesan notifikasi
    val snackbarHostState = remember { SnackbarHostState() }

    // CoroutineScope diperlukan karena showSnackbar() adalah suspend function
    val scope = rememberCoroutineScope()

    // Refresh data saat kembali dari screen edit
    // Ini memastikan data terbaru ditampilkan setelah user mengedit barang
    LaunchedEffect(navController.currentBackStackEntry) {
        barang = repository.getBarangById(barangId)
    }

    // === GUARD: Barang Tidak Ditemukan ===
    if (barang == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Barang tidak ditemukan",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedButton(onClick = { navController.popBackStack() }) {
                    Text("Kembali")
                }
            }
        }
        return
    }

    // Variabel non-null untuk kemudahan akses (menghindari !! di banyak tempat)
    val item = barang!!

    Scaffold(
        containerColor = Color.Transparent,
        // === TOP APP BAR ===
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Detail Barang", fontWeight = FontWeight.ExtraBold, letterSpacing = 1.sp) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    }
                },
                actions = {
                    IconButton(onClick = { showDeleteDialog = true }) {
                        Icon(Icons.Default.Delete, contentDescription = null, tint = Color(0xFFFF7675))
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.White.copy(alpha = 0.8f)
                )
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())  // Konten bisa di-scroll vertikal
        ) {
            // ==========================================
            // GAMBAR BESAR
            // ==========================================
            if (item.gambarUri.isNotEmpty()) {
                // Tampilkan gambar dari URI
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(Uri.parse(item.gambarUri))
                        .crossfade(true)
                        .build(),
                    contentDescription = item.nama,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                        .padding(16.dp)
                        .clip(RoundedCornerShape(16.dp)),
                    contentScale = ContentScale.Crop
                )
            } else {
                // Placeholder: kotak berwarna dengan inisial nama
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                        .padding(16.dp)
                        .clip(RoundedCornerShape(16.dp)),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = item.nama.take(1).uppercase(),
                            fontSize = 48.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }

            // ==========================================
            // NAMA & KATEGORI
            // ==========================================
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                ) {
                    Text(
                        text = item.kategori.uppercase(),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 2.sp,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = item.nama,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Black,
                    textAlign = TextAlign.Center,
                    lineHeight = 38.sp,
                    color = Color(0xFF2D3436)
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // ==========================================
            // HARGA & STOK HIGHLIGHT
            // ==========================================
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                InfoHighlightCard(
                    modifier = Modifier.weight(1f),
                    label = "Harga",
                    value = formatRupiah(item.harga),
                    containerBrush = AppGradients.Primary
                )
                InfoHighlightCard(
                    modifier = Modifier.weight(1f),
                    label = "Stok",
                    value = "${item.stok} Unit",
                    containerBrush = Brush.linearGradient(listOf(Color(0xFF00B894), Color(0xFF55EFC4)))
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // ==========================================
            // CARD INFORMASI DETAIL (GLASS)
            // ==========================================
            Text(
                text = "Informasi Produk",
                fontSize = 16.sp,
                fontWeight = FontWeight.Black,
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp),
                color = Color(0xFF636E72)
            )
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                shape = RoundedCornerShape(24.dp),
                color = Color.White.copy(alpha = 0.6f),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.4f))
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    DetailRow(label = "SKU", value = item.sku.ifEmpty { "-" })
                    HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), thickness = 0.5.dp, color = Color.LightGray.copy(alpha = 0.3f))
                    DetailRow(label = "Berat", value = if (item.berat > 0) "${item.berat} kg" else "-")
                    HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), thickness = 0.5.dp, color = Color.LightGray.copy(alpha = 0.3f))
                    DetailRow(
                        label = "Status",
                        value = if (item.stok > 0) "Tersedia" else "Habis"
                    )
                }
            }

            // ==========================================
            // DESKRIPSI (jika ada)
            // ==========================================
            if (item.deskripsi.isNotEmpty()) {
                Spacer(modifier = Modifier.height(16.dp))
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Deskripsi",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = item.deskripsi,
                            fontSize = 14.sp,
                            lineHeight = 22.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ==========================================
            // TOMBOL EDIT
            // ==========================================
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            ) {
                Button(
                    onClick = { navController.navigate("edit/${item.id}") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
                ) {
                    Icon(Icons.Default.Edit, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Edit Detail Barang", fontWeight = FontWeight.Bold)
                }
            }
        }

        // ==========================================
        // DIALOG KONFIRMASI HAPUS
        // ==========================================
        // AlertDialog muncul di atas konten saat showDeleteDialog = true
        // User harus memilih "Hapus" atau "Batal" sebelum bisa kembali
        if (showDeleteDialog) {
            AlertDialog(
                onDismissRequest = {
                    // Klik di luar dialog atau tombol back → tutup dialog
                    showDeleteDialog = false
                },
                title = {
                    Text("Hapus Barang")
                },
                text = {
                    Text(
                        "Apakah Anda yakin ingin menghapus \"${item.nama}\"?\n\n" +
                        "Tindakan ini tidak dapat dibatalkan."
                    )
                },
                confirmButton = {
                    // Tombol konfirmasi hapus
                    TextButton(
                        onClick = {
                            // 1. Hapus barang dari SharedPreferences
                            repository.hapusBarang(item.id)
                            showDeleteDialog = false

                            // 2. Tampilkan Snackbar notifikasi berhasil
                            scope.launch {
                                snackbarHostState.showSnackbar(
                                    message = "\"${item.nama}\" berhasil dihapus",
                                    duration = SnackbarDuration.Short
                                )
                            }

                            // 3. Kembali ke screen Daftar Barang
                            navController.popBackStack()
                        },
                        colors = ButtonDefaults.textButtonColors(
                            contentColor = MaterialTheme.colorScheme.error  // Warna merah
                        )
                    ) {
                        Text("Hapus")
                    }
                },
                dismissButton = {
                    // Tombol batal — tutup dialog, tidak terjadi apa-apa
                    TextButton(onClick = { showDeleteDialog = false }) {
                        Text("Batal")
                    }
                }
            )
        }
    }
}

@Composable
fun InfoHighlightCard(
    modifier: Modifier = Modifier,
    label: String,
    value: String,
    containerBrush: Brush
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        shadowElevation = 8.dp
    ) {
        Box(
            modifier = Modifier
                .background(containerBrush)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = label,
                    fontSize = 12.sp,
                    color = Color.White.copy(alpha = 0.8f),
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = value,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Black,
                    color = Color.White
                )
            }
        }
    }
}

// =====================================================
// KOMPONEN: DetailRow
// =====================================================

/**
 * DetailRow menampilkan satu baris informasi dengan label di kiri dan nilai di kanan.
 *
 * Layout:
 * │ Label                    Nilai │
 *
 * @param label  Teks label (contoh: "Harga", "Stok", "SKU")
 * @param value  Teks nilai (contoh: "Rp245.000", "24 unit", "AKS-2024-001")
 */
@Composable
fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

// =====================================================
// PREVIEW
// =====================================================

@Preview(showBackground = true, name = "Detail Barang - Light")
@Composable
fun PreviewDetailBarangScreen() {
    MaterialTheme {
        DetailBarangScreen(
            navController = rememberNavController(),
            barangId = 0L
        )
    }
}
