package com.example.unitconverter

import android.graphics.Paint.Style
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.unitconverter.ui.theme.UnitConverterTheme
import kotlin.math.roundToInt
import kotlin.math.roundToLong

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UnitConverterTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // So This surface means is the entire app, therefore add the app's composable fun here.
                    UnitConverter()
                }
            }
        }
    }
}

@Composable
fun UnitConverter() {

    var inputValue by remember{mutableStateOf("")}
    var outputValue by remember{ mutableStateOf("")}
    var inputUnit by remember{ mutableStateOf("Meters")}
    var outputUnit by remember{ mutableStateOf("Meters")}
    var iExpanded by remember{ mutableStateOf(false)} //Drop down menu open or closed.
    var oExpanded by remember{ mutableStateOf(false)}
    val conversionFactor = remember{ mutableStateOf(1.00) }
    val oconversionFactor = remember{ mutableStateOf(1.00) }

    fun convertUnits(){
        val inputValueDouble = inputValue.toDoubleOrNull() ?: 0.0
        //Here "?:" says if input is not desired then return 0.0 value as default.
        val result = (inputValueDouble * conversionFactor.value * 100.0 / oconversionFactor.value).roundToInt() / 100.0
        outputValue = result.toString()
    }


    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        //Here all the UI elements will be stacked BELOW each other
        Text(text = "Unit Converter", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(16.dp))


        OutlinedTextField(value = inputValue, onValueChange ={
            inputValue = it
            convertUnits()
            },
            label = { Text("Enter the value")})
        //👉OutlinedTextField can read what the user types, but it doesn’t keep that text safe on its own.
        //If you don’t give it a variable → the text will vanish every time the UI refreshes (recomposition).

        Spacer(modifier = Modifier.height(16.dp))

        Row {
            Box {
                //Input Box
                Button(onClick = { iExpanded = true }) {
                    Text(inputUnit)
                    Icon(Icons.Default.ArrowDropDown, contentDescription = "Arrow Down")
                }
                DropdownMenu(expanded = iExpanded, onDismissRequest = { iExpanded = false }) {
                    DropdownMenuItem(text = { Text("Centimeters") }, onClick = { iExpanded = false
                        inputUnit = "Centimeters"
                        conversionFactor.value = 0.01
                    convertUnits()
                    })

                    DropdownMenuItem(text = { Text("Meters") }, onClick = { iExpanded = false
                        inputUnit = "Meters"
                        conversionFactor.value = 1.00
                        convertUnits()
                    })

                    DropdownMenuItem(text = { Text("Feet") }, onClick = { iExpanded = false
                        inputUnit = "Feet"
                        conversionFactor.value = 0.3048
                        convertUnits()
                    })
                    }
                }
            Spacer(modifier = Modifier.width(16.dp))
                Box {
                    //Output Box
                    Button(onClick = { oExpanded = true }) {
                        Text(outputUnit)
                        Icon(Icons.Default.ArrowDropDown, contentDescription = "Arrow Down")
                    }
                    DropdownMenu(expanded = oExpanded, onDismissRequest = { oExpanded = false }) {

                        DropdownMenuItem(text = { Text("Centimeters") }, onClick = { iExpanded = false
                            outputUnit = "Centmeters"
                            oconversionFactor.value = 0.01
                            convertUnits() })

                        DropdownMenuItem(text = { Text("Milimeters") }, onClick = { iExpanded = false
                            outputUnit = "Milimeters"
                            oconversionFactor.value = 1.00
                            convertUnits() })

                        DropdownMenuItem(text = { Text("Feet") }, onClick = { iExpanded = false
                            outputUnit = "Feet"
                            oconversionFactor.value = 0.3048
                            convertUnits() })
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("Result: $outputValue $outputUnit",
            style = MaterialTheme.typography.headlineSmall)

    }
    }




@Preview(showBackground = true )
@Composable
fun UnitConverterPreview(){
    UnitConverter()
}









////Here all the UI elements will be stacked NEXT to each other
//            val context = LocalContext.current
//            // context = current app screen reference, needed so                                   Toast knows where to show
//            Button(onClick = { Toast.makeText(context, "thanks for clicking",
//                Toast.LENGTH_LONG).show() })
//            //A Toast in Android is a small popup message that appears at the bottom of the screen for a short time.It’s meant for quick feedback to the user (e.g., "Message sent", "Saved successfully").
//
//            {
//                Text("Click")

//            }
