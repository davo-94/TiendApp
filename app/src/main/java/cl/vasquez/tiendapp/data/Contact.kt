package cl.vasquez.tiendapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entity de Room que representa la tabla de contactos en SQLite
 * Cada instancia de esta clase es una fila en la tabla
 *
 * @Entity indica que esta clase es una tabla de Room
 * tableName define el nombre de la tabla en la bdd
 */
@Entity(tableName =  "contacts")
data class Contact(
    /**
     *@PrimaryKey indica que este campo es la clave primaria
     * autoGenerate = true hace que Room genere automáticamente un ID único
     * cuando insertamos un nuevo contacto con id = 0
     * Inicializamos con 0 pq rom usa 0 como señar para generar un nuevo ID.
     * Room lo reemplazará automáticamente con el siguiente ID disponible
     */
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    /**
     * Nombre del contacto
     * Este contacto se convierte en una columna llamada "nombre" en la tabla
     */

    val nombre: String,
    val telefono: String,
    val correo: String,
    val region: String,
    val mensaje: String
)