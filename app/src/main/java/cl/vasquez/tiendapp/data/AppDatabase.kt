package cl.vasquez.tiendapp.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * Clase principal de la bdd room
 *
 * @Database indica que esta clase es una base datos Room
 * entities = listado de todas las entidades de la bdd
 * version = número de versión del esquema (incrementar al cambiar estructura)
 * exportSchema = false evita exportar el esquema a archivos JSON
 */
@Database(
    entities = [Contact::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    /**
     * Función abstracta que provee acceso al DAO de contactos
     * Room implementará esta funcón automáticamente
     */
    abstract fun contactDao(): ContactDao

    /**
     * Compaion object para implementar el patrón Singleton
     * Esto asegura que solo exista unainstancia de la bdd
     * en toda la app,evitando múltiples conexiones
     */
    companion object {
        /**
         * Volatile garantiza que los cambios en INSTANCE sean visibles inmediatamente
         * para todos los threads (hilos)
         */
        @Volatile
        private var INSTANCE: AppDatabase? = null

        /**
         * Obtiene la instancia única de la base de datos
         * Si no existe, la crea. Si ya existe, la retorna
         *
         * @param context Contexto de Android necesario para crear la DB
         * @return Instancia única de AppDatabase
         */

        fun getDatabase(context: Context): AppDatabase {
            //Si INSTANCE no es null, retornamos la instancia existente
            return INSTANCE ?: synchronized(this) {
                //synchronized evita que múltiples threads creen la db simultáneamente

                //Construimos la bd con Room.databaseBuilder
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "tiendapp_database"
                )
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}