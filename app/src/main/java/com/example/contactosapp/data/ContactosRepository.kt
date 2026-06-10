package com.example.contactosapp.data

import com.example.contactosapp.R
import com.example.contactosapp.model.Contacto

object ContactosRepository {

    val contactos: List<Contacto> = listOf(
        Contacto(
            nombre = "la chona",
            telefono = "+52 55 1234 5678",
            fotoRes = R.drawable.ic_avatar_1
        ),
        Contacto(
            nombre = "la rancherita",
            telefono = "+52 55 2345 6789",
            fotoRes = R.drawable.ic_avatar_2
        ),
        Contacto(
            nombre = "peso pluma",
            telefono = "+52 55 3456 7890",
            fotoRes = R.drawable.ic_avatar_3
        ),
        Contacto(
            nombre = "jose",
            telefono = "+52 55 4567 8901",
            fotoRes = R.drawable.ic_avatar_4
        ),
        Contacto(
            nombre = "challan",
            telefono = "+52 55 5678 9012",
            fotoRes = R.drawable.ic_avatar_5
        ),
        Contacto(
            nombre = "jose jose",
            telefono = "+52 55 6789 0123",
            fotoRes = R.drawable.ic_avatar_6
        ),
        Contacto(
            nombre = "lala",
            telefono = "+52 55 7890 1234",
            fotoRes = R.drawable.ic_avatar_7
        ),
        Contacto(
            nombre = "la chalupa",
            telefono = "+52 55 8901 2345",
            fotoRes = R.drawable.ic_avatar_8
        )
    )
}
