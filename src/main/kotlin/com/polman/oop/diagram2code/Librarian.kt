package com.polman.oop.diagram2code

class Librarian(
    id: String,
    name: String,
    val staffCode: String
) : Person(id, name) {

    init {
        //  Validasi staffCode agar tidak kosong
        require(staffCode.isNotBlank()) { "staffCode tidak boleh kosong" }
    }

    override fun showInfo(): String {
        //  Informasi lengkap mencerminkan peran Librarian
        return "Librarian[id=$id, name=$name, staffCode=$staffCode]"
    }

    override fun calculateFee(daysLate: Int): Double {
        //  Librarian tidak pernah kena denda
        return 0.0
    }
}