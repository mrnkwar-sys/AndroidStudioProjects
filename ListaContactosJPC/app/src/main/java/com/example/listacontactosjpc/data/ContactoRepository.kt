package com.example.listacontactosjpc.data

object ContactoRepository {
    val  lista = listOf(
        Contacto(1, "Juan García", "611123456", 1),
        Contacto(2, "María López", "678456123", 2),
        Contacto(3, "Raúl Cimas", "644789456", 1),
        Contacto(4, "Ana Morantes", "693882147", 2),
        Contacto( 5,  "Carlos Mendoza","622345678",1),
        Contacto( 6,  "Laura Sánchez","655987321", 2),
        Contacto( 7,  "Javier Ruiz","689123789", 1),
        Contacto( 8,  "Elena Navarro","619456852",2),
        Contacto( 9,  "David Torres","633741258",1),
        Contacto( 10, "Sofía Romero","677852963",2),
        Contacto( 11, "Alejandro Gil","649369258",1),
        Contacto( 12, "Marta Domínguez","696147258",2),
        Contacto( 13, "Pablo Ortega","615951753",1),
        Contacto( 14, "Lucía Morales","666357159",2),
        Contacto( 15, "Daniel Castro","608258456",1),
        Contacto( 16, "Carmen Delgado","674963852",2),// Añade más…
    )

    fun getAll(): List<Contacto>{
        return lista
    }

    fun getById(id: Int){

    }
}