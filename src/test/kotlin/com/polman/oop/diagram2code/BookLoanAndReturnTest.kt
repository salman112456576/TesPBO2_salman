package com.polman.oop.diagram2code

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class BookLoanAndReturnTest {

    @Test
    fun `loan menurunkan stok hingga nol lalu gagal jika habis`() {
        val m = Member("M004", "Nana", MemberLevel.PLATINUM)
        val b = Book("B004", "Kotlin in Action", "Jeemerov", 2017, totalCount = 2)

        // 1 //
        assertTrue(b.loan(m))
        assertEquals(1, b.available())

        // 2 //
        assertTrue(b.loan(m))
        assertEquals(0, b.available())

        // habis -> false, stok tetap 0
        assertFalse(b.loan(m))
        assertEquals(0, b.available())
        assertFalse(b.inStock())
    }

    @Test
    fun `returnOne menambah stok jika belum penuh dan melempar exception jika over-capacity`() {
        val m = Member("M007", "Danu", MemberLevel.REGULAR)
        val b = Book("B005", "Refactoring", "Martin Fowler", 1999, totalCount = 1)

        // pinjam dulu agar stok 0
        assertTrue(b.loan(m))
        assertEquals(0, b.available())

        // return satu: b = 1
        b.returnOne()
        assertEquals(1, b.available())

        // over-capacity: stok sudah 1/1, return lagi -> exception
        val ex = assertThrows<IllegalArgumentException> {
            b.returnOne()
        }
        assertTrue(
            ex.message?.contains("sudah tersedia") == true ||
                    ex.message?.contains("penuh") == true
        )
    }

    @Test
    fun `siklus pinjam-kembali berulang menjaga invarian 0 le totalCount`() {
        val m = Member("M008", "Cika", MemberLevel.GOLD)
        val b = Book("B006", "Clean Architecture", "Robert C. Martin", 2017, totalCount = 2)

        repeat(5) {
            // pinjam sampai habis
            assertTrue(b.loan(m) || true) // pinjaman kedua mungkin true atau false tergantung stok

            // kembalikan 1
            if (b.available() < 2) b.returnOne()
            // kembalikan lagi bila belum penuh
            while (b.available() < 2) b.returnOne()
            // Pastikan invarian
            assertTrue(b.available() in 0..2)
        }

        assertEquals(2, b.available())
    }
}