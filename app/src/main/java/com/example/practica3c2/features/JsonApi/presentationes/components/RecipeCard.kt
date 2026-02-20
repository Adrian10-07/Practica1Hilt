package com.example.practica3c2.features.JsonApi.presentationes.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@Composable
fun RecipeCard(
    id: Int,
    title: String,
    imageUrl: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp), // Añadimos un poco de padding interno
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Aquí cargamos la imagen desde la URL de Spoonacular
            AsyncImage(
                model = imageUrl,
                contentDescription = "Imagen de la receta: $title",
                modifier = Modifier
                    .size(80.dp) // Tamaño fijo para que se vea como miniatura
                    .clip(RoundedCornerShape(8.dp)), // Bordes redondeados para la imagen
                contentScale = ContentScale.Crop // Recorta la imagen para llenar el espacio sin deformarse
            )

            Column(
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .fillMaxWidth()
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium, // Un poco más pequeño para nombres largos
                    fontWeight = FontWeight.Bold,
                    maxLines = 2, // Aumentamos a 2 líneas porque los nombres de recetas suelen ser largos
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Dejamos el ID en pequeño por si lo necesitas para depurar o navegar
                Text(
                    text = "ID: $id",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}