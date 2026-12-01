package com.example.recetaapp

import android.app.Application
import coil3.ImageLoader
import coil3.PlatformContext
import coil3.SingletonImageLoader
import coil3.request.CachePolicy

class RecetasApplication : Application(), SingletonImageLoader.Factory {

    // Coil guarda en el disco las imágenes que descarga.
    // Con la caché de disco activada, sin internet reutiliza la copia guardada
    override fun newImageLoader(context: PlatformContext): ImageLoader =
        ImageLoader.Builder(context)
            .diskCachePolicy(CachePolicy.ENABLED)
            .build()
}
