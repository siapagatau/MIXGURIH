# SLATE untuk MIXBUAK: Audit (Fase 0) + Brief (Fase 1)

Keputusan: SLATE diterapkan di Jetpack Compose (bukan WebView). Kontrak `MixerBridge` dan logika audio tidak diubah.

## Audit (FAKTA)
- UI = Compose + Skin Engine (SVG dari repo luar). WebView hanya untuk YouTube.
- Palet lama: `DtxPalette.kt` (latar #111113, panel #3C3C3F, hijau #3DDC84). Dipakai ~190 tempat lewat nama alias.
- 37 warna hardcode unik di Kotlin (49 pemakaian), 19 dialog native, 72 ikon `Icons.*`, 2 layout XML floating.
- README: pita judul bagian berwarna TEMA -> bertentangan dengan SLATE 2.4.
## Inferensi
- Mengganti isi alias palet memindahkan seluruh app ke abu-abu SLATE tanpa menyentuh logika.
## Belum dikerjakan / belum dibaca
- Isi tiap layar secara rinci (StagePanel, ChannelMixer, TaFxPanel, dialog), 37 warna hardcode, ikon, state komponen.
- Kode belum dikompilasi, belum diuji di HP.

## Brief
Pengguna: operator mixer live (ASUMSI), HP kelas menengah, satu/dua tangan.
Tugas 5 detik pertama: tahu mic/channel mana ON, level aman atau clip.
Tiga prinsip: (1) abu-abu dasar, warna = sinyal; (2) status terbaca tanpa warna (label ON, titik); (3) kontrol cukup besar (>=36dp) dan tidak salah pencet.
Dipertahankan: tata letak MixerGrid, Skin Engine. Disesuaikan: palet, bentuk, warna sinyal, header tanpa warna tema.

## Sudah dikerjakan
- `SlateTokens.kt` (token + kamus sinyal), `DtxPalette.kt` (alias -> Slate), `themes.xml` (#18181B).
## Fase 2b (selesai)
- Keputusan: fitur TEMA dipertahankan sebagai pengecualian (pita judul tetap berwarna tema).
- 34 dari 37 warna hardcode diganti token Slate (kuning=peringatan, merah=warn/clip/error, teal=kanal kanan, abu=permukaan).
- Sisa sengaja: StagePanel.kt:314 (latar layar video), skin/SkinHost.kt:634 (efek sentuh skin), ThemeState.kt:11 (aksen default putih).
- Perubahan tampilan yang perlu dicek mata: latar saklar ON kini abu (LED hijau tetap jadi penanda), meter segmen pakai kuning/merah SLATE.
## Berikutnya
1. Dialog native (19) -> gaya SLATE; ikon Material (72) -> satu keluarga stroke seragam.
2. Cek tiap layar: state kosong/error, teks Indonesia terpanjang, landscape, layar kecil.
3. Kompilasi via GitHub Actions dan uji di HP.
