package com.kendang.realpads

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// SLATE: satu-satunya sumber warna & bentuk. Abu-abu bertingkat = hierarki; warna = SINYAL status.
object Slate {
    // Tingkat abu-abu (makin timbul = makin terang)
    val Well = Color(0xFF101014)     // sumur/inset: track fader, input, segmented
    val Page = Color(0xFF18181B)     // dasar halaman
    val Bar = Color(0xFF2D2D31)      // header, bilah atas/bawah
    val Panel = Color(0xFF333338)    // kartu, baris, seksi
    val Window = Color(0xFF38383C)   // badan jendela
    val Raised = Color(0xFF3F3F44)   // sheet melayang
    val Control = Color(0xFF4A4A50)  // tombol & kontrol
    val Hair = Color(0xFF151517)     // pemisah gelap tipis (garis utama)
    val Edge = Color(0xFF5A5A62)     // border kontrol
    val Hilite = Color(0xFF4C4C54)   // highlight tepi atas 1dp

    // Teks
    val TextActive = Color(0xFFFFFFFF)
    val TextPrimary = Color(0xFFE6E6EA)
    val TextTertiary = Color(0xFFB0B0B8)
    val TextSecondary = Color(0xFF909098)
    val TextDisabled = Color(0xFF6A6A72)

    // KAMUS SINYAL: satu warna = satu arti di seluruh aplikasi.
    val Blue = Color(0xFF70A0E0)     // aktif / dipilih / fokus
    val Green = Color(0xFF40C040)    // hidup / normal / berhasil / level aman
    val GreenOn = Color(0xFF08200F)  // teks di atas hijau
    val Yellow = Color(0xFFE0C040)   // peringatan / solo / terkunci / mendekati batas
    val Red = Color(0xFFE04040)      // mute / clip / error / aksi berbahaya
    val Teal = Color(0xFF40C0A0)     // kategori khusus (mis. kanal kanan), bukan hiasan

    // Bentuk
    val RadiusControl = 4.dp
    val RadiusCard = 8.dp
    val RadiusTile = 12.dp
    val RadiusSheet = 16.dp
    val MinTouch = 36.dp
}
