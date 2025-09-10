package com.example.tipcalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tipcalculator.ui.theme.TipCalculatorTheme
import java.text.NumberFormat
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.KeyboardType

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TipCalculatorTheme {
                TipCalculatorTheme {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                    ) {
                        CalculatorTip()
                    }

                }
            }
        }
    }
}

@Composable
fun CalculatorTip() {

    //Elevanto el estado
    var amountInput by remember { mutableStateOf("") }

    val amount = amountInput.toDoubleOrNull() ?: 0.0
    //Le pasamos el monto hacia la función de calculateTip
    val tip = calculateTip(amount)



    Column(
        modifier = Modifier
            //
            .statusBarsPadding()
            .padding(horizontal = 40.dp)
            .verticalScroll(rememberScrollState())
            //
            .safeDrawingPadding(),
        //
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {
        /*
        TextField(
            value = "Hola"

        )*/

        Text(
            text = stringResource(R.string.calculate_tip),
            modifier = Modifier
                .padding(bottom = 16.dp, top = 40.dp)
                //Alineando elemento hacia la izquierda
                .align(alignment = Alignment.Start)
        )
        EditNumberField(
            value = amountInput,
            onValueChange = { amountInput = it },
            modifier = Modifier
                .padding(bottom = 32.dp)
                .fillMaxWidth())
        Text(
            text = stringResource(R.string.tip_amount, tip),
            //Cambiando el tipo de tipografia
            style = MaterialTheme.typography.displaySmall
        )
        //Colocamos un espacio entre los elementos de 150
        Spacer(modifier = Modifier.height(150.dp))
    }
}

private fun calculateTip(amount: Double, tipPercent: Double = 15.0): String {
    val tip = tipPercent / 100 * amount
    //Fomatear el valor de double
    return NumberFormat.getCurrencyInstance().format(tip)
}

@Composable
fun EditNumberField(
    value: String, //Valor del monto
    onValueChange: (String) -> Unit, //La función para cambiar el estado
    modifier: Modifier,
) {
    //Estados
    var amountInput by remember { mutableStateOf("0") }
    var amount = amountInput.toDoubleOrNull() ?: 0.0 //Convertir el estado de amountInput a Double

    //Mandamos llamar la función para calcular el porcentaje
    val tip = calculateTip(amount)

    TextField(
        value = value,
        //it contiene el nuevo valor
        onValueChange = onValueChange,
        //Agregando texto dentro del textFiedl
        label = {Text(stringResource(R.string.bill_amount))},
        singleLine = true,
        //Agregando la parte para el teclado numerico
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = modifier,
    )
}

@Preview(showBackground = true)
@Composable
fun CalculatorTipPreview() {
    TipCalculatorTheme {
        CalculatorTip()
    }
}