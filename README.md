# SmoothCam App (kerangka)

Modul A: Smoother.kt          -> penghalus (dipakai semua mode)
Modul B: CameraRecorder.kt    -> rekam + stabilisasi bawaan CameraX
Modul C: VideoStabilizer.kt   -> stabilisasi file video via FFmpeg vidstab

## PENTING: library FFmpeg
FFmpegKit sudah di-retire resmi dan binarynya dicabut dari Maven Central.
Modul C butuh build FFmpeg yang menyertakan libvidstab (varian GPL, mis. "full-gpl").
1. Ambil file .aar (dari fork komunitas yang kamu percaya, atau build sendiri)
2. Taruh di app/libs/
3. Pastikan package-nya com.arthenica.ffmpegkit (atau sesuaikan import di VideoStabilizer.kt)
Modul A dan B jalan tanpa FFmpeg. Kalau mau coba B saja dulu, hapus VideoStabilizer.kt
dan bagian StabilizeScreen di MainActivity.kt.

## Build
Buka folder ini di Android Studio, sync Gradle, jalankan di HP fisik (kamera emulator kurang bagus).
Catatan lisensi: build FFmpeg GPL mewajibkan app kamu ikut open source (GPL).
