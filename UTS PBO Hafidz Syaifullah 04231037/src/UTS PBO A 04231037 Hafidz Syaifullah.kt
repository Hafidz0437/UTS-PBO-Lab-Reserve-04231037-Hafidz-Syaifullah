// Program Peminjaman Alat Laboratorium

class AlatLab(
    private val nama: String,
    private var stok: Int,
    private var kondisi: String
) {
    // Getter resmi
    fun getNama(): String {
        return nama
    }

    fun getStok(): Int {
        return stok
    }

    fun getKondisi(): String {
        return kondisi
    }

    // Method resmi untuk cek ketersediaan
    fun tersedia(): Boolean {
        return stok > 0 && kondisi == "Baik"
    }

    // Method resmi untuk mengurangi stok (peminjaman)
    fun pinjamAlat(): Boolean {
        if (stok > 0 && kondisi == "Baik") {
            stok--
            return true
        } else {
            return false
        }
    }

    // Method resmi untuk memperbaiki kondisi alat
    fun perbaikiAlat() {
        if (kondisi == "Rusak") {
            kondisi = "Baik"
            println("[Sistem] Alat '$nama' berhasil diperbaiki.")
        } else {
            println("[Sistem] Alat '$nama' sudah dalam kondisi baik.")
        }
    }
}

class Praktikan(val nama: String)

class Laboran(val nama: String) {
    fun verifikasiPeminjaman(alat: AlatLab): Boolean {
        println("[Laboran] $nama sedang memverifikasi alat '${alat.getNama()}'...")
        Thread.sleep(2000) // Delay 2000 milidetik (2 detik) untuk simulasi verifikasi

        return if (alat.pinjamAlat()) {
            println("[Laboran] Peminjaman alat '${alat.getNama()}' disetujui.")
            true
        } else {
            println("[Laboran] Peminjaman ditolak. Alat '${alat.getNama()}' tidak tersedia.")
            false
        }
    }
}

// --- Simulasi Program ---
fun main() {
    // Daftar alat laboratorium
    val daftarAlat = listOf(
        AlatLab("Osiloskop", 2, "Baik"),
        AlatLab("Multimeter", 0, "Baik"),
        AlatLab("Power Supply", 1, "Rusak")
    )

    // Input dari console (IntelliJ IDEA)
    print("Masukkan nama praktikan: ")
    val namaPraktikan = readlnOrNull() ?: ""
    val praktikan = Praktikan(namaPraktikan)

    println("\nDaftar Alat:")
    daftarAlat.forEachIndexed { i, alat ->
        println("${i + 1}. ${alat.getNama()} | Stok: ${alat.getStok()} | Kondisi: ${alat.getKondisi()}")
    }

    print("\nPilih nomor alat yang ingin dipinjam: ")
    // Membaca input, mengubahnya ke Integer secara aman, dan menyesuaikan index (dikurangi 1)
    val pilihanInput = readlnOrNull()?.toIntOrNull()

    if (pilihanInput != null && (pilihanInput - 1) in daftarAlat.indices) {
        val pilihan = pilihanInput - 1
        val alatDipilih = daftarAlat[pilihan]
        val laboran = Laboran("laboran")

        println("\n[Praktikan] ${praktikan.nama} ingin meminjam '${alatDipilih.getNama()}'")
        val status = laboran.verifikasiPeminjaman(alatDipilih)

        if (status) {
            println("[Sistem] Status pinjam: Disetujui")
        } else {
            println("[Sistem] Status pinjam: Ditolak")
        }
    } else {
        println("Pilihan tidak valid.")
    }
}