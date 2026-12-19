package com.kendang.realpads

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Palet kini diturunkan dari SLATE (SlateTokens.kt). Nama lama dipertahankan sebagai alias
// supaya semua pemakai ikut berganti tanpa mengubah logika. Jangan menambah warna baru di sini.
val BgColor = Slate.Page
val PanelColor = Slate.Panel
val PadColor = Slate.Control
val PadLineColor = Slate.Hair
val PadTextColor = Slate.TextTertiary
val CtrlPanelColor = Slate.Well
val TextDim = Slate.TextSecondary
val BackdropColor = BgColor

val AppTextSize = 12.sp
val GroupOuterPaddingV = 8.dp
val GroupOuterPaddingH = 8.dp
val GroupItemSpacing = 6.dp
val ControlIconSize = 24.dp

// Indikator (knob terisi, meter, saklar ON, tombol aktif) = hijau sinyal "hidup", bukan tema.
val IndicatorGreen = Slate.Green
val IndicatorGreenText = Slate.GreenOn
