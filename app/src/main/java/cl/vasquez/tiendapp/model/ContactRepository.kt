package cl.vasquez.tiendapp.model

import android.content.Context
import cl.vasquez.tiendapp.data.Contact
import cl.vasquez.tiendapp.data.ContactDao
import kotlinx.coroutines.flow.Flow
import kotlinx.serialization.json.Json
import java.io.IOException

/**
 * Repository que maneja la lógica de negocio de contactos
 * En MVVM, el Repository es el intermediario entre el ViewModel y las fuentes de datos
 * Puede combinar datos de múltiples fuentes: Room, API REST, archivos locales.
 *
 * @param contactDAO para acceder a la bdd de contactos
 * @param context Contexto de Android para acceder a assets
 */

class ContactRepository(
    //Pasamos por parámetro contactDAO para operaciones CURD en SQLite
    private val contactDao: ContactDao,

    //Necesario para leer regiones.json desde assets
    private val context: Context
) {
    /**
     * Flow es un stream reactivo que emite valores automáticamente cuando cambian
     * Este Flow emite la lita de contactos cada vez que se inserta, actualiza o elimina un contacto
     * en la bdd. El viewModel puede observar estos cabios y actualizar la UI automáticamente
     * sin necesidad de refrescar manualmente
     */

    val allContacts: Flow<List<Contact>> = contactDao.getAllContacts()

    /**Inserta un nuevo contacto en la bdd
     * @param contac Contacto a insertar
     */
    suspend fun insertContact(contact: Contact) {
        contactDao.insertContact(contact)
    }

    /**Obtiene un contacto x id o también devuelve null
     * @param id ID del contact
     * @return Contacto encontrado o null si no existe
     */
    suspend fun getContactById(id: Int): Contact? {
        return contactDao.getContactByID(id)
    }

    /**Elimina un contacto x contact a eliminar
     * @param contact Contacto a eliminar
     */
    suspend fun deleteContact(contact: Contact) {
        contactDao.deleteContact(contact)
    }

    /**
     * Elimina todos los contactos de la bdd
     */
    suspend fun deleteAllContacts(){
        contactDao.deleteAllContacts()
    }

    /**
     * Obtiene el total de contactos guardados.
     * @return Cantidad de contactos (int)
     */
    suspend fun getContactCount(): Int {
        return contactDao.getContactCount()
    }

    /**
     * Carga las regiones de Chile desde el archivo JSON en assets
     * Esta fx lee regiones.json, los parsea y retorna una lista de objetos Region
     * @return Lista de regiones o lista vacía
     */
    fun loadRegines(): List<Region> {
        return try {
            //Abrir el archivo desde assets
            val jsonString = context.assets.open("regiones.json")
                .bufferedReader()
                .use { it.readText() }
            //Parseal el Json a lista de Region
            //Json.decodeFromString es typesafe -> @Serializable
            Json.decodeFromString<List<Region>>(jsonString)
        }catch (e: IOException) {
            //Si hay error al leer el archivo, retornamos lista vacía
            e.printStackTrace()
            emptyList()
        }catch (e: Exception) {
            //Si hay error al parsear JSON, retornamos lista vacía
            e.printStackTrace()
            emptyList()
        }
    }
}