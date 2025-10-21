package jc.dam.juegosimondice

import android.R
import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp

@Composable
fun IU() {
    Botonera()
}

/**
 * Botones de colores
 */
@Composable
fun Botonera() {
    Column {
        Row {
            // Cuatro botones centrados en la pantalla
            Boton(Colores.CLASE_ROJO)
            Boton(Colores.CLASE_AMARILLO)
        }

        Row {
            Boton(Colores.CLASE_AZUL)
            Boton(Colores.CLASE_VERDE)
        }
    }
}
@Composable
fun Boton(enum_color: Colores) {
    Button(
        // utilizamos el color del enum
        colors =  ButtonDefaults.buttonColors(enum_color.color),
        onClick = { Log.d("Juego","Click!") },
        shape = RoundedCornerShape(4.dp),
        border = BorderStroke(1.dp, Color.Black),
        modifier = Modifier
            .size(150.dp)
            .padding(20.dp)
    ) {
        // utilizamos el texto del enum
        Text(text = enum_color.txt, fontSize = 25.sp)
    }
}
/**
 * Preview de la interfaz de usuario
 */

@Preview(showBackground = true)
@Composable
fun IUPreview() {
    IU()
}