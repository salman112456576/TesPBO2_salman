package com.polman.oop.diagram2code

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class BookCreationTest {

    @Test
    fun `membuat Book valid - stok awal sama dengan totalCount dan info memuat stok`() {
        val b = Book(id = "B001", title = "Clean Code", author = "Robert C. Martin", year = 2008, totalCount = 2)
        assertTrue(b.inStock(), "Buku harus instock saat totalCount > 0")
        assertEquals(2, b.available())
        val info = b.info()
        assertTrue(info.contains("Book"), "info harus menampilkan ringkasan")
        // Perbaikan: cek format yang sesuai dengan implementasi Book.info() (menggunakan '=')
        assertTrue(info.contains("stock=2/2"), "info harus memuat stok 2/2 (format stock=available/total)")
    }

    @Test
    fun `gagal membuat Book - id blank atau year tidak wajar`() {
        val exId = assertThrows<IllegalArgumentException> {
            Book(id = "", title = "X", author = "Y", year = 2000, totalCount = 1)
        }
        assertTrue(exId.message?.contains("id") == true)

        val exYear = assertThrows<IllegalArgumentException> {
            Book(id = "B002", title = "X", author = "Y", year = 1200, totalCount = 1)
        }
        assertTrue(exYear.message?.contains("year") == true)
    }

    @Test
    fun `jika totalCount satu - setelah 1 loan menjadi nol dan loan berikutnya false`() {
        // Perubahan: gunakan totalCount = 1 (implementasi Book mengharuskan totalCount > 0)
        val m = Member("M003", "Cicik", MemberLevel.GOLD)
        val b = Book("B003", "One Copy", "Anon", 2020, totalCount = 1)

        // Awal: ada 1 stok
        assertTrue(b.inStock())
        assertEquals(1, b.available())

        // Loan pertama harus berhasil dan membuat stok jadi 0
        assertTrue(b.loan(m))
        assertEquals(0, b.available())
        assertFalse(b.inStock())

        // Loan berikutnya harus false karena stok habis
        assertFalse(b.loan(m))
        assertEquals(0, b.available())
    }
}
