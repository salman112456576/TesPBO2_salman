package com.polman.oop.diagram2code

class Book(
    val id: String,
    val title: String,
    val author: String,
    val year: Int,
    val totalCount: Int
) : Loanable {

    private var availableCount: Int = totalCount

    init {
        // ✅ Validasi konstruktor:
        require(id.isNotBlank()) { "Book.id tidak boleh kosong" }
        require(title.isNotBlank()) { "Book.title tidak boleh kosong" }
        require(author.isNotBlank()) { "Book.author tidak boleh kosong" }
        require(year in 1400..2100) { "Book.year harus di antara 1400 dan 2100" }
        require(totalCount >= 0) { "Book.totalCount tidak boleh negatif" }

        // ✅ Inisialisasi awal
        availableCount = totalCount
    }

    fun inStock(): Boolean {
        // ✅ True jika masih tersedia
        return availableCount > 0
    }

    override fun loan(to: Member): Boolean {
        // ✅ Jika masih tersedia, kurangi stok dan return true
        return if (inStock()) {
            availableCount--
            true
        } else {
            false
        }
    }

    fun returnOne() {
        // ✅ Tambah stok, tapi jangan melebihi totalCount
        if (availableCount >= totalCount) {
            throw IllegalArgumentException("Stok sudah penuh, tidak bisa menambah lagi!")
        }
        availableCount++
    }

    fun available(): Int {
        // ✅ Kembalikan jumlah stok yang tersedia
        return availableCount
    }

    fun info(): String {
        // ✅ Kembalikan ringkasan informatif
        return "Book[id=$id, title=$title, author=$author, year=$year, stock=$availableCount/$totalCount]"
    }
}