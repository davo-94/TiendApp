package cl.vasquez.tiendapp.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * ViewModel para la pantalla Home
 * VM es una clase de Architecture Components que:
 * - Sobrevive a cambios de configuración (rotación de pantalla)
 * -Se destruye cuando la Activity/Fragment se destruye permanentemente
 * - Debe contener solo lógica de presentación, no referencias a Views
 */

class HomeViewModel : ViewModel() {
    /**
     * Lista de URLs de imágenes para el carrusel
     * En una app real, estas imágenes vendrían de una API
     */
    private val carouselImages = listOf(
        "https://picsum.photos/800/400?random=1",
        "https://picsum.photos/800/400?random=2"
    )

    /**
     * Paso 1: Necesitamos guardar qué imagen está mostrando el carrusel
     * Usamos MutableStateFlow para poder cambiar el índice cuando el usuario navegue entre imágenes
     * StateFlow es un contenedor observable - cuando cambia su valor, la UI se actualiza auto.
     * Lo hacemos privado (_) para que solo el ViewModel pueda modificarlo.
     */
    private val _currentImageIndex = MutableStateFlow(0)

    /**
     * Paso 2: Exponemos el índice actual para que la UI pueda observarlo.
     * Usamos asStateFlow() paa convertirlo a solo lectura. Así la UI puede VER el índice actual
     * pero NO puede modificarlo directamente.
     */
    val currentImageIndex: StateFlow<Int> = _currentImageIndex.asStateFlow()

    /**
     * Paso 3: La UI necesita la URL de la imagen actual, no solo el índice
     * Este StateFlow siempre contiene la URL de la primera imagen por ahora.
     * En la UI usamos getCarouselImages() para obtener todas las URLs.
     */
    val currentImageUrl: StateFlow<String> = MutableStateFlow(carouselImages[0])

    /**
     * La UI necesita acceder a todas las imágenes del carrusel.
     * Esta función retorna la lista completa de URLs
     */
    fun getCarouselImages() : List<String> {
        return carouselImages
    }

    /**
     * Cuando el usuario swipea o después de 3 segundos queremos mostrar la siguiente imagen,
     * esta fx incrementa el índice.
     *
     * El operados % ace que sea circular: después de la última imagen vuelve a la primera.
     */
    fun nextImage() {
        _currentImageIndex.value = (_currentImageIndex.value + 1) % carouselImages.size
    }

    /**
     * Si el usuario swipea hacia atrás, mostramos la imagen anterior. Si está en la primera [0]
     * , vamos a la última.
     */
    fun previousImage() {
        val newIndex = _currentImageIndex.value - 1
        _currentImageIndex.value = if (newIndex < 0) {
            carouselImages.size - 1 //volver a la última imagen
        } else {
            newIndex
        }
    }

    /**
     * Si el usuario toca un indicador (dot) específico, saltamos a esa imagen.
     * Validamos que el índice esté dentro del rango válido
     */
    fun goToImage(index: Int) {
        if (index in carouselImages.indices) {
            _currentImageIndex.value = index
        }
    }
}
